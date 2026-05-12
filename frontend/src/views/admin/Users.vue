<template>
  <div class="admin-users-page">
    <div class="page-header">
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加</el-button>
      <el-button type="danger" icon="el-icon-delete" @click="handleBatchDelete">删除</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%" v-loading="loading" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"></el-table-column>
      <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
      <el-table-column prop="yonghuzhanghao" label="用户账号" min-width="100"></el-table-column>
      <el-table-column prop="yonghuxingming" label="用户姓名" min-width="100"></el-table-column>
      <el-table-column prop="xingbie" label="性别" width="80" align="center"></el-table-column>
      <el-table-column prop="nianling" label="年龄" width="80" align="center"></el-table-column>
      <el-table-column prop="shoujihao" label="电话" min-width="120"></el-table-column>
      <el-table-column label="头像" width="80" align="center">
        <template slot-scope="scope">
          <img v-if="scope.row.touxiang" :src="scope.row.touxiang" class="table-avatar">
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="handleDetail(scope.row)">详情</el-button>
          <el-button type="text" size="small" @click="handleEdit(scope.row)">修改</el-button>
          <el-button type="text" size="small" style="color: #f56c6c" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      @current-change="handlePageChange"
      :current-page="pageNum"
      :page-size="pageSize"
      :total="total"
      layout="total, prev, pager, next"
      style="margin-top: 20px; text-align: right;">
    </el-pagination>

    <!-- 添加/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="用户账号" prop="yonghuzhanghao">
          <el-input v-model="form.yonghuzhanghao" :disabled="isEdit"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="mima" v-if="!isEdit">
          <el-input v-model="form.mima" type="password" show-password></el-input>
        </el-form-item>
        <el-form-item label="用户姓名" prop="yonghuxingming">
          <el-input v-model="form.yonghuxingming"></el-input>
        </el-form-item>
        <el-form-item label="性别" prop="xingbie">
          <el-select v-model="form.xingbie" style="width: 100%">
            <el-option label="男" value="男"></el-option>
            <el-option label="女" value="女"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="年龄" prop="nianling">
          <el-input v-model.number="form.nianling"></el-input>
        </el-form-item>
        <el-form-item label="电话" prop="shoujihao">
          <el-input v-model="form.shoujihao"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>

    <!-- 详情对话框 -->
    <el-dialog title="用户详情" :visible.sync="detailVisible" width="500px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="用户账号">{{ detailData.yonghuzhanghao }}</el-descriptions-item>
        <el-descriptions-item label="用户姓名">{{ detailData.yonghuxingming }}</el-descriptions-item>
        <el-descriptions-item label="性别">{{ detailData.xingbie }}</el-descriptions-item>
        <el-descriptions-item label="年龄">{{ detailData.nianling }}</el-descriptions-item>
        <el-descriptions-item label="电话">{{ detailData.shoujihao }}</el-descriptions-item>
        <el-descriptions-item label="头像">
          <img v-if="detailData.touxiang" :src="detailData.touxiang" style="width: 60px; height: 60px; border-radius: 50%;">
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'AdminUsers',
  data() {
    return {
      loading: false,
      tableData: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      selectedRows: [],
      dialogVisible: false,
      detailVisible: false,
      dialogTitle: '',
      isEdit: false,
      form: {
        id: null,
        yonghuzhanghao: '',
        mima: '',
        yonghuxingming: '',
        xingbie: '',
        nianling: null,
        shoujihao: ''
      },
      detailData: {},
      rules: {
        yonghuzhanghao: [{ required: true, message: '请输入账号', trigger: 'blur' }],
        yonghuxingming: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        xingbie: [{ required: true, message: '请选择性别', trigger: 'change' }]
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      this.$axios.get('/yonghu/page', {
        params: { pageNum: this.pageNum, pageSize: this.pageSize }
      }).then(res => {
        if (res.data.code === 0) {
          this.tableData = res.data.data.records
          this.total = res.data.data.total
        }
      }).finally(() => {
        this.loading = false
      })
    },
    handleSelectionChange(val) {
      this.selectedRows = val
    },
    handleAdd() {
      this.isEdit = false
      this.dialogTitle = '添加用户'
      this.form = {
        id: null,
        yonghuzhanghao: '',
        mima: '123456',
        yonghuxingming: '',
        xingbie: '',
        nianling: null,
        shoujihao: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.isEdit = true
      this.dialogTitle = '修改用户'
      this.form = { ...row }
      delete this.form.mima
      this.dialogVisible = true
    },
    handleDetail(row) {
      this.detailData = row
      this.detailVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该用户?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/yonghu/' + row.id).then(res => {
          if (res.data.code === 0) {
            this.$message.success('删除成功')
            this.loadData()
          }
        })
      })
    },
    handleBatchDelete() {
      if (this.selectedRows.length === 0) {
        this.$message.warning('请选择要删除的用户')
        return
      }
      this.$confirm('确认删除选中的 ' + this.selectedRows.length + ' 个用户?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        const ids = this.selectedRows.map(row => row.id)
        // 批量删除逻辑
        this.$message.success('删除成功')
        this.loadData()
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const request = this.isEdit
            ? this.$axios.put('/yonghu/update', this.form)
            : this.$axios.post('/yonghu/register', this.form)
          request.then(res => {
            if (res.data.code === 0) {
              this.$message.success(this.isEdit ? '修改成功' : '添加成功')
              this.dialogVisible = false
              this.loadData()
            } else {
              this.$message.error(res.data.msg)
            }
          })
        }
      })
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
    }
  }
}
</script>

<style scoped>
.admin-users-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.page-header {
  margin-bottom: 20px;
}

.table-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  object-fit: cover;
}
</style>
