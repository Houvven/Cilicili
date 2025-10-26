package com.houvven.cilicili

import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.processing.SymbolProcessorProvider

class RequireWbiAuthProcessorProvider : SymbolProcessorProvider {

    override fun create(environment: SymbolProcessorEnvironment): SymbolProcessor {
        return RequireWbiAuthProcessor(
            codeGenerator = environment.codeGenerator,
            logger = environment.logger
        )
    }
}
