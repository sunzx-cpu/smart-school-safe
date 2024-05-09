import request from '@/config/request.js';

// 获取用户信息
export const getInfo = () => request.get('/getInfo')

// 用户注册
export const register = (params) => request.post('/register', params)