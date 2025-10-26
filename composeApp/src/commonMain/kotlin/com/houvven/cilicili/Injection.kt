package com.houvven.cilicili

import com.houvven.cilicili.network.api.createLoginInfoApi
import com.houvven.cilicili.network.api.createSearchApi
import com.houvven.cilicili.network.api.createVideoApi
import com.houvven.cilicili.network.api.createVideoRcmdApi
import com.houvven.cilicili.network.createKtorfit
import com.houvven.cilicili.paging.VideoRcmdSource
import com.houvven.cilicili.ui.screen.home.HomeViewModel
import com.houvven.cilicili.ui.screen.home.section.HomeScreenPage2ViewModel
import com.houvven.cilicili.ui.screen.login.LoginViewModel
import com.houvven.cilicili.ui.screen.search.SearchResultViewModel
import com.houvven.cilicili.ui.screen.search.SearchViewModel
import com.houvven.cilicili.ui.screen.video.VideoPlayViewModel
import de.jensklingenberg.ktorfit.Ktorfit
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::HomeScreenPage2ViewModel)
    viewModelOf(::VideoPlayViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::SearchResultViewModel)
    viewModelOf(::LoginViewModel)
}

val apiModule = module {
    single { createKtorfit() }
    factory { get<Ktorfit>().createVideoApi() }
    factory { get<Ktorfit>().createVideoRcmdApi() }
    factory { get<Ktorfit>().createSearchApi() }
    factory { get<Ktorfit>().createLoginInfoApi() }
}

val pagingModule = module {
    factoryOf(::VideoRcmdSource)
}