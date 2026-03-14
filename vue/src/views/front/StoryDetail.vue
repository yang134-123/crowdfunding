<template>
  <div class="main-content" style="width: 60%">
    <div class="card" style="padding: 20px">
      <div style="text-align: center; font-size: 24px; margin-bottom: 15px; font-weight: 400">{{ data.story.title }}</div>
      <div style="font-weight: 300; display: flex; justify-content: center; align-items: center; margin-bottom: 40px">发布人：
        <img :src="data.story.userAvatar" alt="" style="display: block; width: 30px; height: 30px; border-radius: 50%">
        <span style="margin-left: 20px">发布时间：{{ data.story.time }}</span>
        <span style="margin-left: 20px">阅读量：{{ data.story.readCount }}</span>
      </div>
      <div v-html="data.story.content" style="margin: 0 20px; color: #666; line-height: 24px"></div>
    </div>

    <div class="card" style="padding: 20px; margin-top: 10px">
      <div style="margin-bottom: 20px">
        <div style="font-size: 20px; margin-bottom: 20px">看看大家怎么说（{{ data.total }}）</div>
        <div>
          <el-input type="textarea" :rows="3" v-model="data.form.content" placeholder="请输入您的评论"></el-input>
        </div>
        <div style="text-align: right; margin-top: 5px">
          <el-button @click="addComment" type="primary">评论</el-button>
        </div>
      </div>
      <div>
        <div v-for="item in data.commentList" :key="item.id" style="display: flex; grid-gap: 20px; margin-bottom: 20px">
          <img :src="item.userAvatar" alt="" style="width: 50px; height: 50px; display: block; border-radius: 50%">
          <div style="flex: 1; border-bottom: 1px solid #ddd; padding-bottom: 10px;">
            <div style="margin-bottom: 10px">
              <span>{{ item.userName }}</span>
              <span style="color: #666; font-size: 13px; margin-left: 10px">{{ item.time }}</span>
            </div>
            <div style="color: #666">{{ item.content }}</div>
          </div>
        </div>
      </div>

      <div v-if="data.total">
        <el-pagination @current-change="loadComment" layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import router from "@/router/index.js";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  id: router.currentRoute.value.query.id,
  story: {},
  commentList: [],
  pageNum: 1,
  pageSize: 5,
  total: 0,
  form: {}
})

const load = () => {
  request.get('/story/selectById/' + data.id).then(res => {
    data.story = res.data
  })
}
load()

const loadComment = () => {
  request.get('/comment/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      storyId: data.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.commentList = res.data?.list || []
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadComment()

const addComment = () => {
  if (!data.form.content) {
    ElMessage.warning('请输入评论内容')
    return
  }
  data.form.userId = data.user.id
  data.form.storyId = data.id
  request.post('/comment/add', data.form).then(res => {
    if (res.code === '200') {
      data.form = {}
      ElMessage.success('评论成功')
      loadComment()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
</script>