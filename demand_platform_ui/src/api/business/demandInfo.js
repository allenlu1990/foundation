import request from '@/utils/request'

// 查询需求任务信息列表(分页)
export function listDemandInfo(query) {
  return request({
    url: '/business/demandInfo/list',
    method: 'get',
    params: query
  })
}

// 查询需求任务信息列表(不分页)
export function listAllDemandInfo(query) {
  return request({
    url: '/business/demandInfo/listNoPage',
    method: 'get',
    params: query
  })
}

// 查询需求任务信息详细
export function getDemandInfo(id) {
  return request({
    url: '/business/demandInfo/' + id,
    method: 'get'
  })
}

// 新增需求任务信息
export function addDemandInfo(data) {
  return request({
    url: '/business/demandInfo',
    method: 'post',
    data: data
  })
}

// 修改需求任务信息
export function updateDemandInfo(data) {
  return request({
    url: '/business/demandInfo',
    method: 'put',
    data: data
  })
}

// 删除需求任务信息
export function delDemandInfo(id) {
  return request({
    url: '/business/demandInfo/' + id,
    method: 'delete'
  })
}

// 导出需求任务信息
export function exportDemandInfo(query) {
  return request({
    url: '/business/demandInfo/export',
    method: 'get',
    params: query
  })
}

// 下载导入模板
export function importTemplate(query) {
  return request({
    url: '/business/demandInfo/importTemplate',
    method: 'get',
    params: query
  })
}