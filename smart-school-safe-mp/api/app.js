import request from '@/config/request.js';

// 获取用户信息
export const getUserInfo = (id) => request.get('/app/api/getUserInfo/' + id)
// 查询轮播图
export const getBannerList = (params) => request.get('/app/api/getBannerList', params)
// 查询公告列表
export const getNoticeList = (params) => request.get('/app/api/getNoticeList', params)
// 查询公告详情
export const getNoticeInfo = (id) => request.get('/app/api/getNoticeInfo/' + id)
// 查询区域列表
export const getAreaList = (params) => request.get('/app/api/getAreaList', params)
// 新增异常记录
export const addErrorRecords = (data) => request.post('/app/api/addErrorRecords', data)
// 查询异常记录列表
export const getErrorRecordsList = (params) => request.get('/app/api/getErrorRecordsList', params)