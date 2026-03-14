<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入名称查询"></el-input>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="名称" width="200" show-overflow-tooltip></el-table-column>
        <el-table-column prop="img" label="图片">
          <template #default="scope">
            <el-image style="width: 50px; height: 50px; display: block; border-radius: 5px" :src="scope.row.img" :preview-src-list="[scope.row.img]" preview-teleported></el-image>
          </template>
        </el-table-column>
        <el-table-column prop="descr" label="简介" show-overflow-tooltip></el-table-column>
        <el-table-column prop="content" label="详情" width="100">
          <template #default="scope">
            <el-button size="small" type="primary" @click="view(scope.row.content)">查看内容</el-button>
          </template>
        </el-table-column>
        <el-table-column prop="total" label="总金额">
          <template v-slot="scope">
            <b style="color: red">{{ scope.row.total }}元</b>
          </template>
        </el-table-column>
        <el-table-column prop="current" label="当前金额">
          <template v-slot="scope">
            <b style="color: red">{{ scope.row.current }}元</b>
          </template>
        </el-table-column>
        <el-table-column prop="account" label="余额">
          <template v-slot="scope">
            <b style="color: red">{{ scope.row.account }}元</b>
          </template>
        </el-table-column>
        <el-table-column prop="start" label="开始日期" width="100"></el-table-column>
        <el-table-column prop="end" label="结束日期" width="100"></el-table-column>
        <el-table-column prop="donateStatus" label="募捐状态">
          <template v-slot="scope">
            <el-tag type="success" v-if="scope.row.donateStatus === '开启'">开启</el-tag>
            <el-tag type="danger" v-if="scope.row.donateStatus === '关闭'">关闭</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="readCount" label="浏览量"></el-table-column>
        <el-table-column prop="no" label="募集编号" width="100"></el-table-column>
        <el-table-column prop="groups" label="募集单位" width="100"></el-table-column>
        <el-table-column prop="phone" label="联系电话" width="100"></el-table-column>
        <el-table-column prop="address" label="单位地址" show-overflow-tooltip></el-table-column>
        <el-table-column prop="time" label="发布时间" width="100"></el-table-column>

        <el-table-column prop="count" label="捐赠次数"></el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" @click="handleAddCost(scope.row.id)">新增事项</el-button>
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="活动信息" v-model="data.formVisible" width="50%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="90px" style="padding: 20px">
        <el-form-item prop="name" label="名称">
          <el-input v-model="data.form.name" placeholder="请输入名称"></el-input>
        </el-form-item>
        <el-form-item prop="img" label="图片">
          <el-upload
              :action="baseUrl + '/files/upload'"
              :headers="{ 'token': data.user.token }"
              :on-success="handleFileUpload"
              list-type="picture"
              :show-file-list="false"
          >
            <img v-if="data.form.img" style="width: 200px; height: 100px; border-radius: 5px; " :src="data.form.img" alt="">
            <div v-else style="width: 200px; height: 150px; border-radius: 5px; border: 1px dashed #ccc; display: flex; align-items: center; justify-content: center">上传图片</div>
          </el-upload>
        </el-form-item>
        <el-form-item prop="descr" label="简介">
          <el-input type="textarea" :rows="3" v-model="data.form.descr" placeholder="请输入简介"></el-input>
        </el-form-item>
        <el-form-item prop="total" label="总金额">
          <el-input-number :min="1" style="width: 200px" v-model="data.form.total" placeholder="请输入总金额"></el-input-number>
        </el-form-item>
        <el-form-item prop="start" label="开始日期">
          <el-date-picker style="width: 100%" v-model="data.form.start" type="date" placeholder="请输入开始日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item prop="end" label="结束日期">
          <el-date-picker style="width: 100%" v-model="data.form.end" type="date" placeholder="请输入结束日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item prop="no" label="募集编号">
          <el-input v-model="data.form.no" placeholder="请输入募集编号"></el-input>
        </el-form-item>
        <el-form-item prop="groups" label="募集单位">
          <el-input v-model="data.form.groups" placeholder="请输入募集单位"></el-input>
        </el-form-item>
        <el-form-item prop="phone" label="联系电话">
          <el-input v-model="data.form.phone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item prop="address" label="单位地址">
          <el-input type="textarea" v-model="data.form.address" placeholder="请输入单位地址"></el-input>
        </el-form-item>
        <el-form-item prop="donateStatus" label="募捐状态">
          <el-radio-group v-model="data.form.donateStatus">
            <el-radio-button label="开启" value="开启"></el-radio-button>
            <el-radio-button label="关闭" value="关闭"></el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item prop="content" label="详情">
          <div style="border: 1px solid #ccc; width: 100%">
            <Toolbar
                style="border-bottom: 1px solid #ccc"
                :editor="editorRef"
                :mode="mode"
            />
            <Editor
                style="height: 500px; overflow-y: hidden;"
                v-model="data.form.content"
                :mode="mode"
                :defaultConfig="editorConfig"
                @onCreated="handleCreated"
            />
          </div>
        </el-form-item>

      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </template>
    </el-dialog>

    <el-dialog title="公益事项" v-model="data.formVisibleCost" width="40%" destroy-on-close>
      <el-form ref="formRef" :model="data.formCost" :rules="data.rulesCost" label-width="90px" style="padding: 20px">
        <el-form-item prop="name" label="事项名称">
          <el-input v-model="data.formCost.name" placeholder="请输入事项名称"></el-input>
        </el-form-item>
        <el-form-item prop="content" label="事项内容">
          <el-input type="textarea" v-model="data.formCost.content" placeholder="请输入事项内容"></el-input>
        </el-form-item>
        <el-form-item prop="money" label="提现金额">
          <el-input-number style="width: 200px" :min="1" v-model="data.formCost.money" placeholder="请输入提现金额"></el-input-number>
        </el-form-item>
        <el-form-item prop="remark" label="备注">
          <el-input :min="1" v-model="data.formCost.remark" placeholder="请输入备注"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisibleCost = false">取 消</el-button>
          <el-button type="primary" @click="addCost">确 定</el-button>
        </span>
      </template>
    </el-dialog>

    <el-dialog title="内容" v-model="data.viewVisible" width="50%" :close-on-click-modal="false" destroy-on-close>
      <div class="editor-content-view" style="padding: 20px" v-html="data.content"></div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.viewVisible = false">关 闭</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>

import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";
import '@wangeditor/editor/dist/css/style.css' // 引入 css
import {onBeforeUnmount, shallowRef} from "vue";
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'

const baseUrl = import.meta.env.VITE_BASE_URL
const formRef = ref()
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  formVisibleCost: false,
  form: {},
  formCost: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  name: null,
  ids: [],
  viewVisible: false,
  content: null,
  rules: {
    name: [
      { required: true, message: '请输入名称', trigger: 'blur' }
    ],
    img: [
      { required: true, message: '请上传图片', trigger: 'blur' }
    ],
    descr: [
      { required: true, message: '请输入简介', trigger: 'blur' }
    ],
    content: [
      { required: true, message: '请输入详情', trigger: 'blur' }
    ],
    total: [
      { required: true, message: '请输入总金额', trigger: 'blur' }
    ],
    start: [
      { required: true, message: '请输入开始日期', trigger: 'blur' }
    ],
    end: [
      { required: true, message: '请输入结束日期', trigger: 'blur' }
    ],
    no: [
      { required: true, message: '请输入募集编号', trigger: 'blur' }
    ],
    groups: [
      { required: true, message: '请输入募集单位', trigger: 'blur' }
    ],
    phone: [
      { required: true, message: '请输入联系电话', trigger: 'blur' }
    ],
    address: [
      { required: true, message: '请输入单位地址', trigger: 'blur' }
    ],
    donateStatus: [
      { required: true, message: '请输入募捐状态', trigger: 'change' }
    ],
  },
  rulesCost: {
    name: [
      { required: true, message: '请输入事项名称', trigger: 'blur' }
    ],
    content: [
      { required: true, message: '请输入事项内容', trigger: 'blur' }
    ],
    money: [
      { required: true, message: '请输入提现金额', trigger: 'blur' }
    ],
  }
})

/* wangEditor5 初始化开始 */
const editorRef = shallowRef()  // 编辑器实例，必须用 shallowRef
const mode = 'default'
const editorConfig = { MENU_CONF: {} }
// 图片上传配置
editorConfig.MENU_CONF['uploadImage'] = {
  headers: {
    token: data.user.token,
  },
  server: baseUrl + '/files/wang/upload',  // 服务端图片上传接口
  fieldName: 'file'  // 服务端图片上传接口参数
}
// 组件销毁时，也及时销毁编辑器，否则可能会造成内存泄漏
onBeforeUnmount(() => {
  const editor = editorRef.value
  if (editor == null) return
  editor.destroy()
})
// 记录 editor 实例，重要！
const handleCreated = (editor) => {
  editorRef.value = editor
}
/* wangEditor5 初始化结束 */

const view = (content) => {
  data.content = content
  data.viewVisible = true
}

const handleAddCost = (activityId) => {
  data.formVisibleCost = true
  data.formCost = { activityId: activityId }
}

const addCost = () => {
  request.post('/activityCost/add', data.formCost).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      load()
      data.formVisibleCost = false
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const load = () => {
  request.get('/activity/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name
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
  request.post('/activity/add', data.form).then(res => {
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
  request.put('/activity/update', data.form).then(res => {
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
    request.delete('/activity/delete/' + id).then(res => {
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
    request.delete("/activity/delete/batch", {data: data.ids}).then(res => {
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
  data.name = null
  load()
}

load()
</script>