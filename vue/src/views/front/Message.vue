<template>
  <div class="main-content" style="width: 55%">
    <div class="card" style="padding: 20px">
      <div style="text-align: center; font-size: 20px; margin-bottom: 20px">发布留言</div>
      <div style="margin-bottom: 5px">
        <el-input type="textarea" :rows="3" v-model="data.form.content" placeholder="请输入您的留言"></el-input>
      </div>
      <div style="text-align: right">
        <el-button type="primary" @click="add">发布留言</el-button>
      </div>
    </div>
    <div style="margin: 10px 0">
      <el-button @click="load" :type="data.current === 'all' ? 'primary' : 'default'">查看所有留言</el-button>
      <el-button @click="loadMe"  :type="data.current === 'me' ? 'primary' : 'default'">只看我的留言</el-button>
    </div>
    <div v-if="data.total === 0" class="card" style="padding: 20px; text-align: center; color: #666">暂无留言...</div>
    <div v-else class="card" style="padding: 20px">
      <div v-for="item in data.tableData" :key="item.id" style="display: flex; grid-gap: 20px; margin-bottom: 20px">
        <img :src="item.userAvatar" alt="" style="width: 50px; height: 50px; display: block; border-radius: 50%">
        <div style="flex: 1; border-bottom: 1px solid #ddd; padding-bottom: 10px;">
          <div style="margin-bottom: 10px; display: flex">
            <div style="flex: 1">
              <span>{{ item.userName }}</span>
              <span style="color: #666; font-size: 13px; margin-left: 10px">{{ item.time }}</span>
            </div>
            <div v-if="item.userId === data.user.id" style="color: #666; cursor: pointer" @click="del(item.id)">删除</div>
          </div>
          <div style="color: #666;">{{ item.content }}</div>
          <div style="margin-top: 10px" v-if="item.reply">
            <div style="margin-bottom: 10px"><span>管理员回复：</span> <span style="color: #666">{{ item.reply }}</span></div>
            <div style="color: #666; font-size: 13px">{{ item.replyTime }}</div>
          </div>
        </div>
      </div>

      <div style="margin-top: 20px" v-if="data.total">
        <el-pagination @current-change="load" layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 5,
  total: 0,
  current: 'all'
})

const load = () => {
  data.current = 'all'
  request.get('/message/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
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
load()

const loadMe = () => {
  data.current = 'me'
  request.get('/message/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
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

const add = () => {
  if (!data.form.content) {
    ElMessage.warning('请输入留言内容')
    return
  }
  data.form.userId = data.user.id
  request.post('/message/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('留言成功')
      data.form = {}
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/message/delete/' + id).then(res => {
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
</script>