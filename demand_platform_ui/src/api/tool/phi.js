import request from '@/utils/request'

// 塞孔检验用户登录
export function phiLogin(query) {
  return request({
    url: '/phi/user/login',
    method: 'get',
    params: query
  })
}

// 塞孔检验用户密码修改
export function updatePassword(data) {
  return request({
    url: '/phi/user/updatePassword',
    method: 'post',
    data: data
  })
}

// 查询塞孔检验记录列表
export function listPhiRecord(query) {
  return request({
    url: '/phi/record/list',
    method: 'get',
    params: query
  })
}

// 查询塞孔检验记录列表
export function listAllPhiRecord(query) {
    return request({
      url: '/phi/record/listNoPage',
      method: 'get',
      params: query
    })
  }

  // 查询塞孔检验记录列表
export function listFullPhiRecord(query) {
  return request({
    url: '/phi/record/listFull',
    method: 'get',
    params: query
  })
}

// 查询塞孔检验记录列表
export function listAllFullPhiRecord(query) {
    return request({
      url: '/phi/record/listFullNoPage',
      method: 'get',
      params: query
    })
  }

// 查询塞孔检验记录详细
export function getPhiRecord(query) {
  return request({
    url: '/phi/record/getInfo',
    method: 'get',
    params: query
  })
}

// 新增塞孔检验记录
export function addPhiRecord(data) {
  return request({
    url: '/phi/record',
    method: 'post',
    data: data
  })
}

// 修改塞孔检验记录
export function updatePhiRecord(data) {
  return request({
    url: '/phi/record',
    method: 'put',
    data: data
  })
}

// 删除塞孔检验记录
export function delPhiRecord(recordId) {
  return request({
    url: '/phi/record/' + recordId,
    method: 'delete'
  })
}

// 导出历史塞孔检验记录
export function exportPhiRecord(query) {
  return request({
    url: '/phi/record/export',
    method: 'get',
    params: query
  })
}

// 根据工单ID获取关联信息
export function getPhiCheckData(query) {
  return request({
    url: '/phi/record/getPhiCheckData',
    method: 'get',
    params: query
  })
}