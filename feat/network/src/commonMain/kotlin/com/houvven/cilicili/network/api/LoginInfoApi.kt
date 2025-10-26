package com.houvven.cilicili.network.api

import com.houvven.cilicili.network.model.result.ResponseResult
import com.houvven.cilicili.network.model.NavUserInfo
import de.jensklingenberg.ktorfit.http.GET

/**
 * 登录基本信息 API
 */
interface LoginInfoApi {

    /**
     * 获取导航栏用户信息（Web端）。
     *
     * 请求方式：GET。
     *
     * 认证方式：仅可Cookie（SESSDATA）。
     *
     * @return JSON对象，包含code（0：成功，-101：账号未登录）、message、ttl（1）和data（信息本体）。
     * data对象包含用户基本信息、等级信息、会员信息、钱包信息等。
     */
    @GET("x/web-interface/nav")
    suspend fun getNavUserInfo(): ResponseResult<NavUserInfo>
}