<template>
  <div class="main-content">
    <div style="font-size: 20px; font-weight: bold; margin-bottom: 20px">我的提现记录（{{ data.total }}）</div>
    <div class="card" style="padding: 20px">
      <div style="margin-bottom: 20px">
        <el-date-picker style="width: 400px; height: 40px" v-model="data.time" type="date" placeholder="请选择提现日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD" />
        <el-button type="info" plain @click="load" style="height: 40px; margin-left: 5px">查询</el-button>
        <el-button type="warning" plain style="margin: 0 10px; height: 40px" @click="reset">重置</el-button>
      </div>

      <div style="margin-bottom: 20px">
        <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
          <el-table-column prop="projectName" label="众筹项目" width="200">
            <template v-slot="scope">
              <a target="_blank" style="color: #2271e6" :href="'/front/detail?type=众筹项目&id=' + scope.row.projectId">{{ scope.row.projectName }}</a>
            </template>
          </el-table-column>
          <el-table-column prop="type" label="账户类型"></el-table-column>
          <el-table-column prop="cardNo" label="账号"></el-table-column>
          <el-table-column prop="money" label="提现金额">
            <template v-slot="scope">
              <b style="color: red">{{ scope.row.money }}元</b>
            </template>
          </el-table-column>
          <el-table-column prop="time" label="提现时间"></el-table-column>

        </el-table>
      </div>
      <div v-if="data.total">
        <el-pagination @current-change="load" layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
      </div>
    </div>


  </div>
</template>

<script setup>

import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";


const formRef = ref()
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  time: null,
  ids: [],
})

const load = () => {
  request.get('/withDraw/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      time: data.time,
      userId: data.user.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}
const add = () => {
  request.post('/withDraw/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update = () => {
  request.put('/withDraw/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    }
  })
}

const save = () => {
  formRef.value.validate(valid => {
    if (valid) {
      data.form.id ? update() : add()
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/withDraw/delete/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success("删除成功")
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}
const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择数据")
    return
  }
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete("/withDraw/delete/batch", {data: data.ids}).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}
const handleSelectionChange = (rows) => {
  data.ids = rows.map(v => v.id)
}

const handleFileUpload = (res) => {
  data.form.img = res.data
}

const reset = () => {
  data.activityName = null
  load()
}

load()
</script>