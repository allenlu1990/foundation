import request from '@/utils/request'

// 查询项目归属表列表
export function listSubject(query) {
  return request({
    url: '/setting/subject/list',
    method: 'get',
    params: query
  })
}

// 查询项目归属表列表
export function listAllSubject(query) {
    return request({
      url: '/setting/subject/listNoPage',
      method: 'get',
      params: query
    })
  }

// 查询项目归属表详细
export function getSubject(id) {
  return request({
    url: '/setting/subject/' + id,
    method: 'get'
  })
}

// 新增项目归属表
export function addSubject(data) {
  return request({
    url: '/setting/subject',
    method: 'post',
    data: data
  })
}

// 修改项目归属表
export function updateSubject(data) {
  return request({
    url: '/setting/subject',
    method: 'put',
    data: data
  })
}

// 查询类型列表
export function getTypeList() {
  return request({
    url: '/setting/subject/getTypeList',
    method: 'get'
  })
}

// 删除项目归属表
export function delSubject(id) {
  return request({
    url: '/setting/subject/' + id,
    method: 'delete'
  })
}

export function importTemplate(query) {
  return request({
    url: '/setting/subject/importTemplate',
    method: 'get',
    params: query
  })
}

// 查询答题记录列表
export function getAnswerList() {
  return request({
    url: '/setting/subject/getAnswerList',
    method: 'get',
  })
}

// 修改答题记录
export function updateAnswerItem(data) {
  return request({
    url: '/setting/subject/updateAnswerItem',
    method: 'post',
    data: data
  })
}

// 清空答题记录
export function clearAnswerItem() {
  return request({
    url: '/setting/subject/clearAnswerItem',
    method: 'get',
  })
}