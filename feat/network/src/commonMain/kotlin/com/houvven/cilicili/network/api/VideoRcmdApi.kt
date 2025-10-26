package com.houvven.cilicili.network.api

import com.houvven.cilicili.network.model.VideoInfo
import com.houvven.cilicili.network.model.result.ResponseResult
import com.houvven.cilicili.network.model.result.VideoRcmdResult
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Query

@Suppress("SpellCheckingInspection")
interface VideoRcmdApi {

    /**
     * 获取单视频推荐列表（web端）。
     *
     * 请求方式：GET。
     *
     * 最多获取40条推荐视频。
     *
     * @return JSON对象，包含code（0：成功，-400：请求错误）、message、ttl（1）和data（推荐列表数组）。
     * data数组中的对象基本同“获取视频详细信息（web端）”中的data对象，但没有分P信息。
     *
     * @param aid 稿件avid，必要（可选），avid与bvid任选一个。
     * @param bvid 稿件bvid，必要（可选），avid与bvid任选一个。
     */
    @GET("x/web-interface/archive/related")
    suspend fun getSingleVideoRcmds(
        @Query("aid") aid: Long? = null,
        @Query("bvid") bvid: String? = null
    ): ResponseResult<List<VideoInfo>>

    /**
     * 获取首页视频推荐列表（web端）。
     *
     * 请求方式：GET。
     *
     * 认证方式：Cookie（SESSDATA）。
     *
     * 最多获取30条推荐视频、直播及推荐边栏。
     *
     * @param freshType 相关性，非必要，默认为4，值越大推荐内容越相关。
     * @param pageSize 单页返回的记录条数，非必要，默认为12，留空即最大值为30。
     * @param freshIndex 当前翻页号，非必要，以1开始。
     * @param freshIndex1h 当前翻页号（一小时前？），非必要，以1开始，默认与freshIndex内容相同。
     * @param brush 刷子？，非必要，以1开始，默认与freshIndex内容相同。
     * @param fetchRow 本次抓取的最后一行行号，非必要，1递归加上本次抓取总行数。
     * @param webLocation 网页位置，非必要，主页为1430650。
     * @param yNum 普通列数，非必要，一行中视频、直播及广告数。
     * @param lastYNum 总列数，非必要，普通列数 + 边栏列数。
     * @param feedVersion V8，非必要，作用尚不明确。
     * @param homepageVer 首页版本，非必要，默认为1。
     * @param screen 浏览器视口大小，非必要，水平在前垂直在后以减号分割。
     * @param seoInfo 空，非必要，作用尚不明确。
     * @param lastShowlist 上次抓取的视频av号列表，非必要，av与数字间用下划线分隔，若视频UP主已关注则中间再插入n。
     * @param uniqId ???，非必要，作用尚不明确。
     * @param wRid WBI签名，非必要，见WBI签名。
     * @param wts UNIX时间戳，非必要，见WBI签名。
     *
     * @return JSON对象，包含code（0：成功，-400：请求错误）、message、ttl（1）和data（包含item数组的推荐列表等）。
     * data中的item数组包含视频、直播等信息。
     */
    @GET("x/web-interface/wbi/index/top/feed/rcmd")
    suspend fun getHomeVideoRcmds(
        @Query("fresh_type") freshType: Int? = 4,
        @Query("ps") pageSize: Int? = 12,
        @Query("fresh_idx") freshIndex: Int? = null,
        @Query("fresh_idx_1h") freshIndex1h: Int? = null,
        @Query("brush") brush: Int? = null,
        @Query("fetch_row") fetchRow: Int? = null,
        @Query("web_location") webLocation: Long? = null,
        @Query("y_num") yNum: Int? = null,
        @Query("last_y_num") lastYNum: Int? = null,
        @Query("feed_version") feedVersion: String? = null,
        @Query("homepage_ver") homepageVer: Int? = 1,
        @Query("screen") screen: String? = null,
        @Query("seo_info") seoInfo: String? = null,
        @Query("last_showlist") lastShowlist: String? = null,
        @Query("uniq_id") uniqId: String? = null,
        @Query("w_rid") wRid: String? = null,
        @Query("wts") wts: Long? = null
    ): ResponseResult<VideoRcmdResult>

}