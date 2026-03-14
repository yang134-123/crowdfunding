<template>
  <div class="main-content" style="width: 60%">
    <div class="card" style="padding: 20px">
      <div style="display: flex; margin-bottom: 20px; grid-gap: 40px">
        <img style="display: block; width: 400px; height: 350px" :src="data.obj.img" alt="">
        <div style="flex: 1">
          <div style="display: flex; align-items: center">
            <div style="flex: 1; font-size: 24px">{{ data.obj.name }}</div>
            <div style="color: #666">浏览：{{ data.obj.readCount }} 次</div>
          </div>
          <div style="display: flex; align-items: center; grid-gap: 40px; margin-top: 30px">
            <div>
              <el-progress :width="150" indeterminate type="dashboard" :percentage="data.obj.percentage">
                <template #default="{ percentage }">
                  <div style="font-size: 24px; margin-bottom: 10px; font-weight: bold">{{ percentage }}%</div>
                  <div style="font-size: 13px;" v-if="data.obj.donateStatus === '开启'">募捐中</div>
                  <div style="font-size: 13px;" v-if="data.obj.donateStatus === '关闭'">募捐结束</div>
                </template>
              </el-progress>
            </div>
            <div style="font-size: 20px">
              <div style="color: red; margin-bottom: 20px">募捐总额：{{ data.obj.total }} 元</div>
              <div style="color: orange">当前捐赠：{{ data.obj.current }} 元</div>
            </div>
          </div>
          <div style="margin-top: 30px; color: #666">
            累计捐赠次数：{{ data.obj.count }} 次
          </div>
          <div style="margin-top: 20px">
            <el-button @click="handleAddDonate" :disabled="data.obj.donateStatus === '关闭'" type="primary"
                       size="large" style="width: 200px; height: 40px">我要捐赠</el-button>
            <span style="margin-left: 20px; font-size: 18px">
              <span style="color: red" v-if="data.obj.donateStatus === '开启'">募捐进行中</span>
              <span style="color: #666" v-if="data.obj.donateStatus === '关闭'">募捐已结束</span>
            </span>
          </div>
        </div>
      </div>

      <div style="background-color: #fff6e0; border-radius: 10px; padding: 15px; margin-bottom: 40px" v-if="data.type === '公益活动'">
        <div style="font-size: 18px; margin-bottom: 10px">主办方信息</div>
        <div style="color: #666; margin-bottom: 10px">
          <span style="margin-right: 40px">募集编号：{{ data.obj.no }}</span>
          <span style="margin-right: 40px">募集单位：{{ data.obj.groups }}</span>
          <span>联系电话：{{ data.obj.phone }}</span>
        </div>
        <div style="color: #666">单位地址：{{ data.obj.address }}</div>
      </div>

      <div style="background-color: #fff6e0; border-radius: 10px; padding: 15px; margin-bottom: 40px" v-if="data.type === '众筹项目'">
        <div style="display: flex; align-items: center"><b>受益人信息：</b>
          性别：<el-tag type="primary" style="margin-right: 20px">{{ data.obj.sex }}</el-tag>
          年龄：<el-tag type="primary" style="margin-right: 20px">{{ data.obj.age }}</el-tag>
          所在地：<el-tag type="primary" style="margin-right: 20px">{{ data.obj.location }}</el-tag>
          事由：<el-tag type="primary">{{ data.obj.descr }}</el-tag>
        </div>
      </div>

      <div  v-if="data.type === '公益活动'" style="background-color: #eee; border-radius: 5px; padding: 10px; margin-bottom: 40px"><b>简介：</b> {{ data.obj.descr }}</div>

      <div style="padding:  0 10px" v-html="data.obj.content"></div>
    </div>

    <el-dialog title="捐赠信息" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="90px" style="padding: 20px">
        <el-form-item prop="money" label="捐赠金额">
          <el-button @click="data.form.money = item" v-for="item in [1, 5, 10, 15, 20, 50, 100]">{{ item }}元</el-button>
          <div style="margin-top: 5px"><el-input-number :min="1" placeholder="其他金额" v-model="data.form.money" style="width: 150px"></el-input-number></div>
        </el-form-item>
        <el-form-item prop="payType" label="支付方式">
          <el-radio-group v-model="data.form.payType" style="margin-top: 5px">
            <el-radio value="微信支付"><img src="@/assets/imgs/img.png" alt="" style="width: 100px"></el-radio>
            <el-radio value="支付宝"><img src="@/assets/imgs/img_1.png" alt="" style="width: 100px"></el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item prop="payAccount" label="支付账户">
          <el-input v-model="data.form.payAccount" placeholder="请输入支付的账户"></el-input>
        </el-form-item>
        <el-form-item prop="blessing" label="祝福">
          <el-input type="textarea" :rows="3" v-model="data.form.blessing" placeholder="请输入您的祝福"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="addDonate">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import router from "@/router/index.js";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";


const formRef = ref()
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  type: router.currentRoute.value.query.type,
  id: router.currentRoute.value.query.id,
  obj: {},
  formVisible: false,
  form: {},
  rules: {
    money: [
      { required: true, message: '请输入捐赠金额', trigger: 'blur' }
    ],
    payType: [
      { required: true, message: '请选择支付方式', trigger: 'change' }
    ],
    payAccount: [
      { required: true, message: '请输入支付账户', trigger: 'blur' }
    ],
  }
})

const handleAddDonate = () => {
  data.formVisible = true
  data.form = {}
  data.form.fid = data.id
  data.form.type = data.type
  data.form.userId = data.user.id
}

const addDonate = () => {
  formRef.value.validate(valid => {
    if (valid) {
      request.post('/donate/add', data.form).then(res => {
        if (res.code === '200') {
          ElMessage.success('操作成功')
          data.formVisible = false
          load()
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}

const updateActivityReadCount = () => {
  request.put('/activity/updateReadCount/' + data.id).then(res => {
    data.obj.readCount = res.data.readCount
  })
}

const loadActivity = () => {
  request.get('/activity/selectById/' + data.id).then(res => {
    data.obj = res.data
    data.obj.percentage = ((data.obj.current / data.obj.total) * 100).toFixed(0)
  })
}

const loadProject = () => {
  request.get('/project/selectById/' + data.id).then(res => {
    data.obj = res.data
    data.obj.percentage = ((data.obj.current / data.obj.total) * 100).toFixed(0)
  })
}

const load = () => {
  if (data.type === '公益活动') {
    loadActivity()
    updateActivityReadCount()
  } else {
    loadProject()
  }
}
load()

</script>