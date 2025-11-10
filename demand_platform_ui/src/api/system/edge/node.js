import request from '@/utils/request'

// 查询工序表列表
export function listNode(query, deviceNumber) {
  return request({
    url: '/edge/node/list/' + deviceNumber,
    method: 'get',
    params: query
  })
}

// 查询工序表详细
export function getNode(nodeId, deviceNumber) {
  return request({
    url: '/edge/node/'+ deviceNumber + '/' + nodeId,
    method: 'get'
  })
}

// 新增工序表
export function addNode(data, deviceNumber) {
  return request({
    url: '/edge/node/' + deviceNumber,
    method: 'post',
    data: data
  })
}

// 修改工序表
export function updateNode(data, deviceNumber) {
  return request({
    url: '/edge/node/' + deviceNumber,
    method: 'put',
    data: data
  })
}

// 删除工序表
export function delNode(nodeId, deviceNumber) {
  return request({
    url: '/edge/node/' + deviceNumber + '/' + nodeId,
    method: 'delete'
  })
}

// 导出工序表
export function exportNode(query, deviceNumber) {
  return request({
    url: '/edge/node/export/' + deviceNumber,
    method: 'get',
    params: query
  })
}