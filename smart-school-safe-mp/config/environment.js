const environment = {
	// 开发环境配置
	development: {
		// 本地部署的后端
		// baseURL: 'http://localhost:9090',
		baseURL: 'http://192.168.0.106:9090',
		webSocketURL: 'ws://192.168.0.106:9090/websocket/message'
	}
}

module.exports = {
	environment: environment[process.env.NODE_ENV]
}