import App from './App'
import Vue from 'vue'
import uView from 'uni_modules/uview-ui'
import zConfig from '@/uni_modules/z-paging/components/z-paging/js/z-paging-config'

zConfig.setConfig({
	//配置分页默认pageSize为15
	'default-page-size': '10',
	//配置空数据图默认描述文字为：空空如也~~
	'empty-view-text': '空空如也~~',
	//...
})

Vue.use(uView)
Vue.use(zConfig)

Vue.config.productionTip = false

App.mpType = 'app'

import store from '@/store';

const app = new Vue({
  store,
  ...App
})

// 引入请求封装，将app参数传递到配置中
require('@/config/http.interceptor.js')(app)

app.$mount()