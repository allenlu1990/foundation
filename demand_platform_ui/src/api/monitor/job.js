import request from '@/utils/request'

// 查询定时任务调度列表
export function listTriggerJob(query) {
  return request({
    url: '/monitor/job/triggerJobList',
    method: 'get',
    params: query
  })
}

// 查询订阅回调函数列表
export function listRecallFunctions(query) {
  return request({
    url: '/monitor/job/subscriptionRecallFunctions',
    method: 'get',
    params: query
  })
}

// 查询定时任务调度列表
export function listJob(query) {
  return request({
    url: '/monitor/job/list',
    method: 'get',
    params: query
  })
}

// 查询定时任务调度列表
export function listAllJob(query) {
  return request({
    url: '/monitor/job/listNoPage',
    method: 'get',
    params: query
  })
}

// 查询定时任务调度详细
export function getJob(jobId) {
  return request({
    url: '/monitor/job/' + jobId,
    method: 'get'
  })
}

// 新增定时任务调度
export function addJob(data) {
  return request({
    url: '/monitor/job',
    method: 'post',
    data: data
  })
}

// 修改定时任务调度
export function updateJob(data) {
  return request({
    url: '/monitor/job',
    method: 'put',
    data: data
  })
}

// 删除定时任务调度
export function delJob(jobId) {
  return request({
    url: '/monitor/job/' + jobId,
    method: 'delete'
  })
}

// 导出定时任务调度
export function exportJob(query) {
  return request({
    url: '/monitor/job/export',
    method: 'get',
    params: query
  })
}

// 任务状态修改
export function changeJobStatus(job) {
  // const data = {
  //   jobId,
  //   status
  // }
  return request({
    url: '/monitor/job/changeStatus',
    method: 'put',
    data: job
  })
}


// 定时任务立即执行一次
export function runJob(data) {
  return request({
    url: '/monitor/job/run',
    method: 'put',
    data: data
  })
}