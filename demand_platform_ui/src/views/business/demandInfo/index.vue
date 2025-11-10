<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="68px">
      <el-form-item label="工厂" prop="factoryId">
        <el-select v-model="queryParams.factoryId"  placeholder="请选择工厂" clearable filterable size="small" >
          <el-option
            v-for="dict in factoryOptions"
            :key="dict.factoryId"
            :label="dict.factoryName"
            :value="dict.factoryId"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="标准工序" prop="procedureName">
        <el-input
          v-model="queryParams.procedureName"
          placeholder="请输入标准工序"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工位" prop="workStationName">
        <el-input
          v-model="queryParams.workStationName"
          placeholder="请输入工位"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类" prop="category">
        <el-select v-model="queryParams.category" placeholder="请选择分类" clearable size="small">
          <el-option
            v-for="dict in categoryOptions"
            :key="dict.dictValue"
            :label="dict.dictLabel"
            :value="dict.dictLabel"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="任务名称" prop="taskName">
        <el-input
          v-model="queryParams.taskName"
          placeholder="请输入任务名称"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="需求上线时间" label-width="100px">
        <el-date-picker
          v-model="dateRange"
          size="small"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['business:demand:add']"
        >新增</el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
          type="danger"
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          icon="el-icon-upload2"
          size="mini"
          @click="handleImport"
          v-hasPermi="['business:demand:import']"
        >导入</el-button>
      </el-col>
    </el-row>

    <el-table v-loading="loading" :data="demandInfoList" @selection-change="handleSelectionChange">
      <!-- <el-table-column type="selection" width="55" align="center" /> -->
      <el-table-column label="编码" align="center" prop="id" width="60"/>
      <el-table-column label="工厂" align="center" prop="factoryId" :formatter="factoryIdFormat" width="60"/>
      <el-table-column label="标准工序" align="center" prop="procedureName" :show-overflow-tooltip="true"/>
      <el-table-column label="工位" align="center" prop="workStationName" :show-overflow-tooltip="true"/>
      <el-table-column label="分类" align="center" prop="category" :show-overflow-tooltip="true"/>
      <el-table-column label="任务名称" align="center" prop="taskName" min-width="150" :show-overflow-tooltip="true"/>
      <el-table-column label="需求上线时间" align="center" prop="onlineTime" width="90"/>
      <el-table-column label="创建人" align="center" prop="createName" />
      <el-table-column label="需求文档" align="center" >
        <el-table-column label="计划时间" align="center" prop="demandPlanTime" width="90">
          <template slot-scope="{row}">
            <span :class="getTimeClass(row.demandPlanTime, row.demandActualTime)">{{row.demandPlanTime}}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际时间" align="center" prop="demandActualTime" width="90"/>
        <el-table-column label="天数差" align="center" prop="demandSubDays" >
          <template slot-scope="{row}">
            <span :class="getSubDaysClass(row.demandSubDays)">{{row.demandSubDays}}</span>
          </template>
        </el-table-column>
      </el-table-column>
      <el-table-column label="功能文档" align="center" >
        <el-table-column label="计划时间" align="center" prop="functionPlanTime" width="90">
          <template slot-scope="{row}">
            <span :class="getTimeClass(row.functionPlanTime, row.functionActualTime)">{{row.functionPlanTime}}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际时间" align="center" prop="functionActualTime" width="90"/>
        <el-table-column label="天数差" align="center" prop="functionSubDays" >
          <template slot-scope="{row}">
            <span :class="getSubDaysClass(row.functionSubDays)">{{row.functionSubDays}}</span>
          </template>
        </el-table-column>
      </el-table-column>
      <el-table-column label="功能测试" align="center" >
        <el-table-column label="计划时间" align="center" prop="testPlanTime" width="90">
          <template slot-scope="{row}">
            <span :class="getTimeClass(row.testPlanTime, row.testActualTime)">{{row.testPlanTime}}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际时间" align="center" prop="testActualTime" width="90"/>
        <el-table-column label="天数差" align="center" prop="testSubDays" >
          <template slot-scope="{row}">
            <span :class="getSubDaysClass(row.testSubDays)">{{row.testSubDays}}</span>
          </template>
        </el-table-column>
      </el-table-column>
      <el-table-column label="开发上线" align="center" >
        <el-table-column label="计划时间" align="center" prop="onlinePlanTime" width="90">
          <template slot-scope="{row}">
            <span :class="getTimeClass(row.onlinePlanTime, row.onlineActualTime)">{{row.onlinePlanTime}}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际时间" align="center" prop="onlineActualTime" width="90"/>
        <el-table-column label="天数差" align="center" prop="onlineSubDays" >
          <template slot-scope="{row}">
            <span :class="getSubDaysClass(row.onlineSubDays)">{{row.onlineSubDays}}</span>
          </template>
        </el-table-column>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="120">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['business:demand:edit']"
          >修订</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleDetail(scope.row)"
            v-hasPermi="['business:demand:detail']"
          >详情</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改需求任务信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="720px" append-to-body :close-on-click-modal="false">
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="工厂" prop="factoryId">
              <el-select v-model="form.factoryId" placeholder="请选择" :disabled="form.id != null" >
                <el-option
                  v-for="dict in factoryOptions"
                  :key="dict.factoryId"
                  :label="dict.factoryName"
                  :value="dict.factoryId"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标准工序" prop="procedureName">
              <el-input v-model="form.procedureName" placeholder="请输入标准工序" :readonly="isView" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工位" prop="workStationName">
              <el-input v-model="form.workStationName" placeholder="请输入工位" :readonly="isView" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="分类">
              <el-select v-model="form.category" placeholder="请选择分类" :disabled="isView">
                <el-option
                  v-for="dict in categoryOptions"
                  :key="dict.dictValue"
                  :label="dict.dictLabel"
                  :value="dict.dictLabel"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="20">
            <el-form-item label="任务名称" prop="taskName">
              <el-input v-model="form.taskName" placeholder="请输入任务名称" :readonly="isView" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="需求描述" prop="demandDesc">
              <el-input type="textarea" :rows="4" v-model="form.demandDesc" :readonly="isView" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="需求上线时间" prop="onlineTime">
              <el-date-picker clearable 
                v-model="form.onlineTime"
                type="date"
                value-format="yyyy-MM-dd"
                :disabled="isView"
                placeholder="选择需求上线时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="isView" label="创建人" prop="createName">
              <el-input v-model="form.createName" readonly/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-collapse v-model="activeNames">
          <el-collapse-item title="需求文档" name="1">
            <el-row>
              <el-col :span="12">
                <el-form-item label="计划时间" prop="demandPlanTime">
                  <el-date-picker clearable 
                    v-model="form.demandPlanTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择计划时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="实际时间" prop="demandActualTime">
                  <el-date-picker clearable 
                    v-model="form.demandActualTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择实际时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>
          </el-collapse-item>
          <el-collapse-item title="功能文档" name="2">
            <el-row>
              <el-col :span="12">
                <el-form-item label="计划时间" prop="functionPlanTime">
                  <el-date-picker clearable 
                    v-model="form.functionPlanTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择计划时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="实际时间" prop="functionActualTime">
                  <el-date-picker clearable 
                    v-model="form.functionActualTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择实际时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>
          </el-collapse-item>
          <el-collapse-item title="功能测试" name="3">
            <el-row>
              <el-col :span="12">
                <el-form-item label="计划时间" prop="testPlanTime">
                  <el-date-picker clearable 
                    v-model="form.testPlanTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择计划时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="实际时间" prop="testActualTime">
                  <el-date-picker clearable 
                    v-model="form.testActualTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择实际时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>
          </el-collapse-item>
          <el-collapse-item title="开发上线" name="4">
            <el-row>
              <el-col :span="12">
                <el-form-item label="计划时间" prop="onlinePlanTime">
                  <el-date-picker clearable 
                    v-model="form.onlinePlanTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择计划时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="实际时间" prop="onlineActualTime">
                  <el-date-picker clearable 
                    v-model="form.onlineActualTime"
                    type="date"
                    value-format="yyyy-MM-dd"
                    :disabled="isView"
                    placeholder="选择实际时间">
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>
          </el-collapse-item>
        </el-collapse>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 需求任务信息导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload
        ref="upload"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url"
        :disabled="upload.isUploading"
        :on-progress="handleFileUploadProgress"
        :on-success="handleFileSuccess"
        :auto-upload="false"
        drag
      >
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">
          将文件拖到此处，或
          <em>点击上传</em>
        </div>
        <div class="el-upload__tip" slot="tip">
          <el-link type="info" style="font-size:12px" @click="importTemplate">下载模板</el-link>
        </div>
        <div class="el-upload__tip" style="color:red" slot="tip">提示：仅允许导入“xls”或“xlsx”格式文件！</div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listDemandInfo, getDemandInfo, delDemandInfo, addDemandInfo, updateDemandInfo, exportDemandInfo, importTemplate } from "@/api/business/demandInfo";
import { listAllFactory } from "@/api/base/factory";
import { getToken } from "@/utils/auth";
import { getFormatDate } from "@/utils/dateUtil";

export default {
  name: "DemandInfo",
  data() {
    return {
      // 折叠面板展开的模块参数
      activeNames: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 总条数
      total: 0,
      // 需求任务信息表格数据
      demandInfoList: [],
      // 日期范围
      dateRange: [],
      // 默认工厂
      factoryIds: [],
      // 工厂字典
      factoryOptions:[],
      // 分类字典
      categoryOptions: [],
      // 是否查看详情标志
      isView: false,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 用水量导入参数
      upload: {
        // 是否显示弹出层
        open: false,
        // 弹出层标题
        title: "",
        // 设置上传的请求头部
        headers: { Authorization: "Bearer " + getToken() },
        // 上传的地址
        url: process.env.VUE_APP_BASE_API + "/business/demandInfo/importData"
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 20,
        factoryId: undefined,
        factoryIdList: undefined,
        procedureName: undefined,
        workStationName: undefined,
        category: undefined,
        taskName: undefined,
        // onlineTime: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        factoryId: [
          { required: true, message: "工厂不能为空", trigger: "blur" }
        ],
        procedureName: [
          { required: true, message: "标准工序不能为空", trigger: "blur" }
        ],
        workStationName: [
          { required: true, message: "工位不能为空", trigger: "blur" }
        ],
        category: [
          { required: true, message: "分类不能为空", trigger: "blur" }
        ],
        taskName: [
          { required: true, message: "任务名称不能为空", trigger: "blur" }
        ],
        demandDesc: [
          { required: true, message: "需求描述不能为空", trigger: "blur" }
        ],
        onlineTime: [
          { required: true, message: "需求上线时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.factoryIds = this.$route.matched[this.$route.matched.length - 1].props.default.factoryIds;
    this.getFactoryOptions();
    this.getDicts("demand_task_category").then(response => {
      this.categoryOptions = response.data;
    });
  },
  methods: {
    /** 获取工厂字典数据 */
    getFactoryOptions() {
      listAllFactory().then(response => {
        this.factoryOptions = response.rows.filter(factory => this.factoryIds.indexOf(factory.factoryId) >= 0);
        this.getList();
      });
    },
    /** 查询需求任务信息列表 */
    getList() {
      // 设置查询中工厂参数
      if (this.factoryIds != null && this.factoryIds.length > 0) {
        if (this.queryParams.factoryId) {
          this.queryParams.factoryIdList = undefined;
        } else {
          this.queryParams.factoryIdList = this.factoryIds.toString();
        }
      }
      this.loading = true;
      listDemandInfo(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.demandInfoList = response.rows;
        this.demandInfoList.forEach(info => {
          info.demandSubDays = this.getSubDays(info.demandPlanTime, info.demandActualTime);
          info.functionSubDays = this.getSubDays(info.functionPlanTime, info.functionActualTime);
          info.testSubDays = this.getSubDays(info.testPlanTime, info.testActualTime);
          info.onlineSubDays = this.getSubDays(info.onlinePlanTime, info.onlineActualTime);
        });
        this.total = response.total;
        this.loading = false;
      });
    },
    // 工厂字典翻译
    factoryIdFormat(row, column) {
      if (row.factoryId) {
        return this.factoryOptions.filter(factory => factory.factoryId === row.factoryId).map(factory => factory.factoryName).toString();
      }
      return this.selectDictLabel(this.factoryOptions, row.factoryId);
    },
    getTimeClass(planTime, actualTime) {
      return (!actualTime && planTime) && planTime < getFormatDate(new Date(), 'yyyy-MM-dd') ? "over-time-text" : "";
    },
    getSubDays(planTime, actualTime) {
      if (planTime && actualTime) {
        return parseInt((new Date(planTime).getTime() - new Date(actualTime).getTime()) / (24 * 60 * 60 * 1000));
      } else {
        return undefined;
      }
    },
    getSubDaysClass(subDays) {
      return subDays !== undefined && subDays < 0 ? "over-time-text" : "";
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!=1
      this.multiple = !selection.length
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        factoryId: undefined,
        procedureName: undefined,
        workStationName: undefined,
        category: undefined,
        taskName: undefined,
        demandDesc: undefined,
        onlineTime: undefined,
        demandPlanTime: undefined,
        demandActualTime: undefined,
        functionPlanTime: undefined,
        functionActualTime: undefined,
        testPlanTime: undefined,
        testActualTime: undefined,
        onlinePlanTime: undefined,
        onlineActualTime: undefined,
        status: "0",
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        remark: undefined
      };
      this.isView = false;
      this.activeNames = ["1", "2", "3", "4"];
      this.resetForm("form");
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      if (this.factoryOptions != null && this.factoryOptions.length > 0){
        this.form.factoryId = this.factoryOptions[0].factoryId;
      }
      this.open = true;
      this.title = "添加需求任务信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDemandInfo(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修订需求任务信息";
      });
    },
    /** 修改按钮操作 */
    handleDetail(row) {
      this.reset();
      this.isView = true;
      const id = row.id || this.ids
      getDemandInfo(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "需求任务信息详情";
      });
    },
    /** 提交按钮 */
    submitForm: function() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != undefined) {
            updateDemandInfo(this.form).then(response => {
              if (response.code === 200) {
                this.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              } else {
                this.msgError(response.msg);
              }
            });
          } else {
            addDemandInfo(this.form).then(response => {
              if (response.code === 200) {
                this.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              } else {
                this.msgError(response.msg);
              }
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$confirm('是否确认删除需求任务信息编号为"' + ids + '"的数据项?', "警告", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning"
        }).then(function() {
          return delDemandInfo(ids);
        }).then(() => {
          this.getList();
          this.msgSuccess("删除成功");
        }).catch(function() {});
    },
    /** 导出按钮操作 */
    handleExport() {
      const queryParams = this.queryParams;
      this.$confirm('是否确认导出所有需求任务信息数据项?', "警告", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning"
        }).then(function() {
          return exportDemandInfo(queryParams);
        }).then(response => {
          this.download(response.msg);
        }).catch(function() {});
    },
    /** 导入操作 */
    handleImport(){
      this.upload.title = "导入需求任务数据";
      this.upload.open = true;
    },
  
    importTemplate(){
      importTemplate().then(response => {
          this.download(response.msg);
      });
    },
  
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true;
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false;
      this.upload.isUploading = false;
      this.$refs.upload.clearFiles();
      this.$alert(response.msg, "导入结果", { dangerouslyUseHTMLString: true });
      this.getList();
    },
    // 提交上传文件
    submitFileForm() {
      this.$refs.upload.submit();
    }
  },
};
</script>
<style lang="scss" scoped>
  .over-time-text {
    color: red;
  }
</style>