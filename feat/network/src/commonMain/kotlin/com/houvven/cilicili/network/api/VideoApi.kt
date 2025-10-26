package com.houvven.cilicili.network.api

import com.houvven.cilicili.RequireWbiAuth
import com.houvven.cilicili.network.model.VideoInfo
import com.houvven.cilicili.network.model.VideoStream
import com.houvven.cilicili.network.model.result.ResponseResult
import com.houvven.cilicili.network.model.result.VideoDetailResult
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Query


@Suppress("SpellCheckingInspection")
interface VideoApi {

    /**
     * 获取视频流地址（web端）。
     *
     * 请求方式：GET。
     *
     * 认证方式：Cookie（SESSDATA）。
     *
     * 鉴权方式：Wbi 签名。
     *
     * 关于视频流会员鉴权：
     * - 获取 720P 及以上清晰度视频时需要登录（Cookie）
     * - 获取高帧率（1080P60）/ 高码率（1080P+）/ HDR / 杜比视界 视频时需要有大会员的账号登录（Cookie）
     * - 获取会员专属视频时需要登录（Cookie）
     * - 部分特殊视频（如平台宣传片、活动视频等）不需要大会员账号认证
     *
     * 获取 url 有效时间为 120min，超时失效需要重新获取。
     *
     * 部分视频会有分段，需要特别注意（FLV 格式已下线，不可能出现分段）。
     *
     * 若视频有分P，仅为单P视频的 url，换P则需传参对应 CID 重新获取。
     *
     * @param avid 稿件 avid，必要（可选），avid 与 bvid 任选一个。
     * @param bvid 稿件 bvid，必要（可选），avid 与 bvid 任选一个。
     * @param cid 视频 cid，必要。
     * @param gaiaSource view-card，必要（非必要），无Cookie(SESSDATA)时需要此参数，有则Cookie(SESSDATA)时不需要。
     * @param qn 视频清晰度选择，非必要。未登录默认 32（480P），登录后默认 64（720P）。
     *           含义：6=240P 极速，16=360P 流畅，32=480P 清晰，64=720P 高清，74=720P60 高帧率，
     *           80=1080P 高清，100=智能修复，112=1080P+ 高码率，116=1080P60 高帧率，
     *           120=4K 超清，125=HDR 真彩色，126=杜比视界，127=8K 超高清。
     *           DASH 格式时无效。
     * @param fnval 视频流格式标识，非必要，默认值为1（MP4 格式）。
     *              含义：0=FLV 格式（已下线），1=MP4 格式，16=DASH 格式，64=是否需求 HDR 视频，
     *              128=是否需求 4K 分辨率，256=是否需求杜比音频，512=是否需求杜比视界，
     *              1024=是否需求 8K 分辨率，2048=是否需求 AV1 编码，4048=所有可用 DASH 视频流。
     *              使用 OR 运算结合功能。
     * @param fnver 视频流版本标识，非必要，目前恒为 0。
     * @param fourk 是否允许 4K 视频，非必要。画质最高 1080P：0（默认），画质最高 4K：1。
     * @param session 非必要，从视频播放页的 HTML 中设置 window.__playinfo__ 处获取，
     *                或者通过 buvid3 + 当前UNIX毫秒级时间戳 经过md5获取。
     * @param otype 非必要，固定为json。
     * @param type 非必要，目前为空。
     * @param platform 非必要，pc：web播放（默认值，视频流存在 referer鉴权），
     *                 html5：移动端 HTML5 播放（仅支持 MP4 格式，无 referer 鉴权可以直接使用video标签播放）。
     * @param highQuality 是否高画质，非必要。platform=html5时，此值为1可使画质为1080p。
     * @param tryLook 未登录高画质，非必要。为 1 时可以不登录拉到 64 和 80 清晰度。
     *
     * @return JSON对象，包含code（0：成功，-400：请求错误，-404：无视频）、message、ttl（1）和data（数据本体）。
     * data对象包含视频流信息：
     * - FLV/MP4格式：durl数组包含视频分段流信息
     * - DASH格式：dash对象包含视频流、伴音流、杜比音效、无损音轨等信息
     */
    @GET("x/player/wbi/playurl")
    @RequireWbiAuth
    suspend fun getPlayUrl(
        @Query("avid") avid: Long? = null,
        @Query("bvid") bvid: String? = null,
        @Query("cid") cid: Long,
        @Query("gaia_source") gaiaSource: String? = null,
        @Query("qn") qn: Int? = null,
        @Query("fnval") fnval: Int? = null,
        @Query("fnver") fnver: Int? = null,
        @Query("fourk") fourk: Int? = null,
        @Query("session") session: String? = null,
        @Query("otype") otype: String? = null,
        @Query("type") type: String? = null,
        @Query("platform") platform: String? = null,
        @Query("high_quality") highQuality: Int? = null,
        @Query("try_look") tryLook: Int? = null
    ): ResponseResult<VideoStream>

    @GET("x/web-interface/wbi/view")
    suspend fun getVideoInfo(
        @Query("aid") aid: Long? = null,
        @Query("bvid") bvid: String? = null
    ): ResponseResult<VideoInfo>

    @GET("x/web-interface/view/detail")
    suspend fun getVideoDetailInfo(
        @Query("aid") aid: Long? = null,
        @Query("bvid") bvid: String? = null
    ): ResponseResult<VideoDetailResult>
}