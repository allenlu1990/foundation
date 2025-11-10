import request from '@/utils/request'

// 查询工厂表列表
export function listFactory(query) {
  return request({
    url: '/base/factory/list',
    method: 'get',
    params: query
  })
}

// 查询工厂表列表
export function listAllFactory(query) {
    return request({
      url: '/base/factory/listNoPage',
      method: 'get',
      params: query
    })
  }

// 查询工厂表详细
export function getFactory(factoryId) {
  return request({
    url: '/base/factory/' + factoryId,
    method: 'get'
  })
}

// 新增工厂表
export function addFactory(data) {
  return request({
    url: '/base/factory',
    method: 'post',
    data: data
  })
}

// 修改工厂表
export function updateFactory(data) {
  return request({
    url: '/base/factory',
    method: 'put',
    data: data
  })
}

// 删除工厂表
export function delFactory(factoryId) {
  return request({
    url: '/base/factory/' + factoryId,
    method: 'delete'
  })
}

// 导出工厂表
export function exportFactory(query) {
  return request({
    url: '/base/factory/export',
    method: 'get',
    params: query
  })
}

// 根据角色ID查询工厂信息
export function roleFactorySelect(roleId) {
    return request({
      url: '/base/factory/roleFactorySelect/' + roleId,
      method: 'get'
    })
  }