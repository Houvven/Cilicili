package com.houvven.cilicili.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.diamondedge.logging.logging
import com.houvven.cilicili.network.api.VideoRcmdApi
import com.houvven.cilicili.network.model.VideoInfo

class VideoRcmdSource(private val api: VideoRcmdApi) : PagingSource<Int, VideoInfo>() {

    companion object {
        private val log = logging()
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, VideoInfo> {
        val page = params.key ?: 1
        val pageSize = params.loadSize

        return try {
            val resp = api.getHomeVideoRcmds(pageSize = pageSize, freshIndex = page)
            val data = requireNotNull(resp.data?.items)

            val prevKey = if (page > 1) page - 1 else null
            val nextKey = if (data.isEmpty()) null else page + 1

            log.debug { "page: $page, pageSize: $pageSize, data size: ${data.size}, prevKey: $prevKey, nextKey: $nextKey" }

            LoadResult.Page(
                data = data,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, VideoInfo>): Int? {
        return state.anchorPosition?.let { pos ->
            state.closestPageToPosition(pos)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(pos)?.nextKey?.minus(1)
        }
    }

}