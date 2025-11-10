import request from '@/utils/request'

// 查询工序表列表
export function listMachine(query, deviceNumber) {
  return request({
    url: '/edge/machine/list/' + deviceNumber,
    method: 'get',
    params: query
  })
}

// 查询工序表详细
export function getMachine(machineId, deviceNumber) {
  return request({
    url: '/edge/machine/' + deviceNumber + '/' + machineId,
    method: 'get'
  })
}

// 新增工序表
export function addMachine(data, deviceNumber) {
  return request({
    url: '/edge/machine/' + deviceNumber,
    method: 'post',
    data: data
  })
}

// 修改工序表
export function updateMachine(data, deviceNumber) {
  return request({
    url: '/edge/machine/' + deviceNumber,
    method: 'put',
    data: data
  })
}

// 删除工序表
export function delMachine(machineId, deviceNumber) {
  return request({
    url: '/edge/machine/' + deviceNumber+ '/' + machineId,
    method: 'delete'
  })
}

// 导出工序表
export function exportMachine(query, deviceNumber) {
  return request({
    url: '/edge/machine/export/' + deviceNumber,
    method: 'get',
    params: query
  })
}

export function getVersions(type) {
  return request({
    url: '/edge/machine/versions/' + type,
    method: 'get'
  })
}

export function changeVersion(type, deviceNumber, query) {
  return request({
    url: '/edge/machine/changeVersion/' + type + '/' + deviceNumber,
    method: 'get',
    params: query
  })
}