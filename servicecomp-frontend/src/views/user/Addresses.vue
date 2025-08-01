<template>
  <div class="addresses-container">
    <div class="header">
      <h2>收货地址管理</h2>
      <el-button type="primary" @click="showAddDialog">添加新地址</el-button>
    </div>

    <el-row :gutter="20">
      <el-col :span="8" v-for="address in addresses" :key="address.id">
        <el-card class="address-card">
          <div class="address-info">
            <h3>{{ address.recipient_name }}</h3>
            <p>{{ address.detailed_address }}</p>
            <p>{{ address.phone }}</p>
          </div>
          <div class="address-actions">
            <el-button type="danger" link @click="handleDelete(address)">
              删除
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 添加地址对话框 -->
    <el-dialog v-model="dialogVisible" title="添加新地址" width="50%">
      <el-form :model="addressForm" :rules="rules" ref="addressFormRef" label-width="100px">
        <el-form-item label="收货人" prop="recipient_name">
          <el-input v-model="addressForm.recipient_name" />
        </el-form-item>
        <el-form-item label="详细地址" prop="detailed_address">
          <el-input v-model="addressForm.detailed_address" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="手机号码" prop="phone">
          <el-input v-model="addressForm.phone" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">
            确定
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getUserAddresses, addAddress, deleteAddress } from '../../api/addresses'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useAuthStore } from '../../store/auth'

const addresses = ref([])
const dialogVisible = ref(false)
const addressFormRef = ref(null)
const authStore = useAuthStore()

const addressForm = ref({
  customer_id: '',
  recipient_name: '',
  detailed_address: '',
  phone: ''
})

const rules = {
  recipient_name: [{ required: true, message: '请输入收货人姓名', trigger: 'blur' }],
  detailed_address: [{ required: true, message: '请输入详细地址', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号码', trigger: 'blur' },
  ]
}

const loadAddresses = async () => {
  try {
    const userId = authStore.userId
    const data = await getUserAddresses(userId)
    addresses.value = data
  } catch (error) {
    ElMessage.error('获取地址列表失败')
  }
}

const showAddDialog = () => {
  addressForm.value = { 
    customer_id: authStore.userId,
    recipient_name: '',
    detailed_address: '',
    phone: ''
  }
  dialogVisible.value = true
}

const handleDelete = async (address) => {
  try {
    await ElMessageBox.confirm('确定要删除这个地址吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteAddress(address.id)
    ElMessage.success('删除成功')
    loadAddresses()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleSubmit = async () => {
  if (!addressFormRef.value) return
  
  await addressFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await addAddress(addressForm.value)
        ElMessage.success('添加成功')
        dialogVisible.value = false
        loadAddresses()
      } catch (error) {
        ElMessage.error('添加失败')
      }
    }
  })
}

onMounted(() => {
  loadAddresses()
})
</script>

<style scoped>
.addresses-container {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.header h2 {
  margin: 0;
}

.address-card {
  margin-bottom: 20px;
}

.address-info {
  margin-bottom: 15px;
}

.address-info h3 {
  margin: 0 0 10px 0;
}

.address-info p {
  margin: 5px 0;
  color: #606266;
}

.address-actions {
  display: flex;
  justify-content: flex-end;
}
</style> 