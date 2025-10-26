package com.houvven.cilicili

import com.google.devtools.ksp.processing.CodeGenerator
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.KSPLogger
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSFunctionDeclaration

class RequireWbiAuthProcessor(
    private val codeGenerator: CodeGenerator,
    private val logger: KSPLogger
) : SymbolProcessor {

    private val httpAnnotations = setOf(
        "de.jensklingenberg.ktorfit.http.GET",
        "de.jensklingenberg.ktorfit.http.POST",
        "de.jensklingenberg.ktorfit.http.PUT",
        "de.jensklingenberg.ktorfit.http.DELETE",
        "de.jensklingenberg.ktorfit.http.PATCH",
        "de.jensklingenberg.ktorfit.http.HEAD",
        "de.jensklingenberg.ktorfit.http.OPTIONS"
    )

    override fun process(resolver: Resolver): List<KSAnnotated> {
        val symbols = resolver.getSymbolsWithAnnotation("com.houvven.cilicili.RequireWbiAuth")
        val urls = mutableListOf<String>()
        val sourceFiles = mutableSetOf<com.google.devtools.ksp.symbol.KSFile>()

        symbols.filterIsInstance<KSFunctionDeclaration>().forEach { function ->
            // 收集包含注解的源文件
            function.containingFile?.let { sourceFiles.add(it) }
            
            // 查找函数上的HTTP注解
            function.annotations.forEach { annotation ->
                val annotationName = annotation.annotationType.resolve().declaration.qualifiedName?.asString()
                if (annotationName in httpAnnotations) {
                    // 获取注解的value参数
                    val value = annotation.arguments.firstOrNull { it.name?.asString() == "value" }?.value
                        ?: annotation.arguments.firstOrNull()?.value // 如果没有命名参数，取第一个参数

                    if (value != null) {
                        urls.add(value.toString())
                        logger.info("Found URL: $value on function ${function.simpleName.asString()}")
                    }
                }
            }
        }

        // 生成代码
        if (urls.isNotEmpty()) {
            generateCode(urls, sourceFiles.toList())
        }

        return emptyList()
    }

    private fun generateCode(urls: List<String>, sourceFiles: List<com.google.devtools.ksp.symbol.KSFile>) {
        val file = codeGenerator.createNewFile(
            dependencies = Dependencies(true, *sourceFiles.toTypedArray()),
            packageName = "com.houvven.cilicili.generated",
            fileName = "WbiAuthUrls"
        )

        file.bufferedWriter().use { writer ->
            writer.write(
                """
                |package com.houvven.cilicili.generated
                |
                |object WbiAuthUrls {
                |    val urls: List<String> = listOf(
                |${urls.joinToString(",\n") { "        \"$it\"" }}
                |    )
                |}
                |
                """.trimMargin()
            )
        }

        logger.info("Generated WbiAuthUrls.kt with ${urls.size} URLs")
    }
}