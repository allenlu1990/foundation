<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script>
export default  {
  name:  'App'
}
</script>

<style>
/* html {
  filter: grayscale(.95);
  -webkit-filter: grayscale(.95);
} */
/** 表格样式设置 */
.el-table--border:after,.el-table--group:after,.el-table:before {
    background-color: #c9cfd1;

}
.el-table--border,.el---group {
border-color:  #c9cfd1;
}

.el-table td,.el-table th.is-leaf {
border-bottom: 1px solid  #c9cfd1;

}

.el-table--border th,.el-table--border th.gutter:last-of-type {
  border-bottom: 1px solid  #c9cfd1;

}

.el-table--border td,.el-table--border th {
  border-right: 1px solid  #c9cfd1;

}

.el-table--medium th {
  padding: 5px;
}

.el-table--medium td {
  padding: 1px;
}

.el-table {
  font-size: 13px;
}

/** 菜单样式设置 */
.el-submenu__title {
  height: 40px;
  line-height: 40px;
	font-size: 13px;
}

.el-submenu .el-menu-item {
  height: 35px;
  line-height: 35px;
	font-size: 14px;
}

/* to fix 竖向滚动条被fixed列覆盖bug */
.el-table__fixed-right {
  margin-right: 17px !important; 
} 
 
/* .el-table__fixed{
  margin-top: 6px !important;
  height: 100% !important;
} */

</style>
