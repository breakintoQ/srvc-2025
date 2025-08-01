<template>
  <div class="dishes-management">
    <div class="page-header">
      <h2>菜品管理</h2>
      <el-button type="primary" @click="showAddDialog">添加菜品</el-button>
    </div>

    <!-- 菜品列表 -->
    <el-table 
      :data="dishes" 
      style="width: 100%" 
      v-loading="loading"
      @row-click="handleRowClick"
    >
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="菜品名称" />
      <el-table-column prop="daily_price" label="价格" width="120">
        <template #default="scope">
          ¥{{ scope.row.daily_price?.toFixed(2) }}
        </template>
      </el-table-column>
      <el-table-column prop="inventory" label="库存" width="100" />
      <el-table-column prop="created_at" label="创建时间" width="180">
        <template #default="scope">
          {{ new Date(scope.row.created_at).toLocaleString() }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button type="primary" link @click.stop="handleEdit(scope.row)">编辑</el-button>
          <el-button type="danger" link @click.stop="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 菜品详情对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="菜品详情"
      width="500px"
    >
      <div v-if="currentDish" class="dish-detail">
        <div class="detail-item">
          <span class="label">菜品名称：</span>
          <span>{{ currentDish.title }}</span>
        </div>
        <div class="detail-item">
          <span class="label">价格：</span>
          <span>¥{{ currentDish.daily_price?.toFixed(2) }}</span>
        </div>
        <div class="detail-item">
          <span class="label">库存：</span>
          <span>{{ currentDish.inventory }}</span>
        </div>
        <div class="detail-item">
          <span class="label">创建时间：</span>
          <span>{{ new Date(currentDish.created_at).toLocaleString() }}</span>
        </div>
        <div class="detail-item">
          <span class="label">更新时间：</span>
          <span>{{ new Date(currentDish.updated_at).toLocaleString() }}</span>
        </div>
      </div>
    </el-dialog>

    <!-- 添加菜品对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑菜品' : '添加菜品'"
      width="500px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="菜品名称" prop="title">
          <el-input v-model="form.title" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="价格" prop="daily_price">
          <el-input-number 
            v-model="form.daily_price" 
            :min="0" 
            :precision="2" 
            :step="0.1"
            placeholder="请输入价格"
          />
        </el-form-item>
        <el-form-item label="库存" prop="inventory">
          <el-input-number 
            v-model="form.inventory" 
            :min="0" 
            :precision="0"
            placeholder="请输入库存"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAllDishes, addDish, deleteDish, updateDish, getDishById } from '../../api/admin'

// 状态变量
const dishes = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const detailDialogVisible = ref(false)
const isEdit = ref(false)
const currentDish = ref(null)
const formRef = ref(null)
const form = ref({
  title: '',
  daily_price: 0,
  inventory: 0
})

// 表单验证规则
const rules = {
  title: [
    { required: true, message: '请输入菜品名称', trigger: 'blur' },
    { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  daily_price: [
    { required: true, message: '请输入价格', trigger: 'blur' },
    { type: 'number', min: 0, message: '价格必须大于0', trigger: 'blur' }
  ],
  inventory: [
    { required: true, message: '请输入库存', trigger: 'blur' },
    { type: 'number', min: 0, message: '库存必须大于等于0', trigger: 'blur' }
  ]
}

// 获取菜品列表
const fetchDishes = async () => {
  loading.value = true
  try {
    const response = await getAllDishes()
    console.log(response)
    dishes.value = response // 直接使用返回的数组
  } catch (error) {
    ElMessage.error('获取菜品列表失败')
  } finally {
    loading.value = false
  }
}

// 处理提交
const handleSubmit = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    if (isEdit.value) {
      // 更新菜品时，必须包含id字段
      const requestData = {
        id: currentDish.value.id,
        title: form.value.title,
        daily_price: form.value.daily_price,
        inventory: form.value.inventory
      }
      console.log(requestData)
      await updateDish(requestData)
      ElMessage.success('更新成功')
    } else {
      // 添加菜品时，不需要id字段
      const requestData = {
        title: form.value.title,
        daily_price: form.value.daily_price,
        inventory: form.value.inventory
      }
      await addDish(requestData)
      ElMessage.success('添加成功')
    }
    
    dialogVisible.value = false
    await fetchDishes()
  } catch (error) {
    if (error === false) {
      ElMessage.warning('请完善表单信息')
      return
    }
    console.error('操作失败：', error)
    ElMessage.error(isEdit.value ? '更新失败' : '添加失败')
  }
}

// 重置表单
const resetForm = () => {
  form.value = {
    title: '',
    daily_price: 0,
    inventory: 0
  }
  if (formRef.value) {
    formRef.value.resetFields()
  }
}

// 打开添加对话框
const showAddDialog = () => {
  isEdit.value = false
  resetForm()
  dialogVisible.value = true
}

// 打开编辑对话框
const handleEdit = (dish) => {
  isEdit.value = true
  currentDish.value = dish
  form.value = {
    title: dish.title,
    daily_price: dish.daily_price,
    inventory: dish.inventory
  }
  dialogVisible.value = true
}

// 处理删除
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这个菜品吗？', '提示', {
      type: 'warning'
    })
    await deleteDish(row.id)
    ElMessage.success('删除成功')
    await fetchDishes()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

// 处理行点击
const handleRowClick = async (row) => {
  try {
    const response = await getDishById(row.id)
    currentDish.value = response
    detailDialogVisible.value = true
  } catch (error) {
    ElMessage.error('获取菜品详情失败')
  }
}

onMounted(() => {
  fetchDishes()
})
</script>

<style scoped>
.dishes-management {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.dish-detail {
  padding: 20px;
}

.detail-item {
  margin-bottom: 15px;
  display: flex;
  align-items: center;
}

.detail-item .label {
  font-weight: bold;
  width: 100px;
  color: #606266;
}

.detail-item span:not(.label) {
  color: #303133;
}
</style> 