import request from '@/utils/request'

// 查询工序表列表
export function listSmartUnit(query, deviceNumber) {
  return request({
    url: '/edge/smartUnit/list/' + deviceNumber,
    method: 'get',
    params: query
  })
}

// 查询工序表详细
export function getSmartUnit(smartUnitId, deviceNumber) {
  return request({
    url: '/edge/smartUnit/' + deviceNumber + '/' + smartUnitId,
    method: 'get'
  })
}

// 新增工序表
export function addSmartUnit(data, deviceNumber) {
  return request({
    url: '/edge/smartUnit/' + deviceNumber,
    method: 'post',
    data: data
  })
}

// 修改工序表
export function updateSmartUnit(data, deviceNumber) {
  return request({
    url: '/edge/smartUnit/' + deviceNumber,
    method: 'put',
    data: data
  })
}

// 删除工序表
export function delSmartUnit(smartUnitId, deviceNumber) {
  return request({
    url: '/edge/smartUnit/' + deviceNumber + '/' + smartUnitId,
    method: 'delete'
  })
}

// 导出工序表
export function exportSmartUnit(query, deviceNumber) {
  return request({
    url: '/edge/smartUnit/export/' + deviceNumber,
    method: 'get',
    params: query
  })
}