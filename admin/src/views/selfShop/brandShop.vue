<template>
	<div class="brand-shop-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">自营商城</span>
			<h1 class="brand-shop-page__title">商品品牌</h1>
			<p class="brand-shop-page__desc">管理商品品牌信息，支持添加、修改与删除品牌及关键字配置</p>
		</div>

		<div class="nf-filter-card">
			<div class="brand-shop-page__filter-header">快捷操作</div>
			<div class="brand-shop-page__filter-body">
				<div class="brand-shop-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="dataSelect">刷新</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card brand-shop-page__table-card">
			<div class="brand-shop-page__toolbar">
				<el-button
					size="small"
					type="primary"
					icon="document"
					:disabled="!isAuth('brandShop:add')"
					@click="addNotice"
				>添加品牌</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="tableData.data" stripe>
				<el-table-column prop="id" label="编号" width="80"></el-table-column>
				<el-table-column prop="name" label="品牌名称"></el-table-column>
				<el-table-column prop="keyword" label="品牌关键字"></el-table-column>
				<el-table-column prop="createtime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button
							size="mini"
							type="primary"
							:disabled="!isAuth('brandShop:update')"
							@click="updates(scope.$index, scope.row)"
						>修改</el-button>
						<el-button
							size="mini"
							type="danger"
							:disabled="!isAuth('brandShop:delete')"
							@click="deletes(scope.row)"
						>删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="brand-shop-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="size"
					:current-page="page"
					layout="total,sizes, prev, pager, next"
					:total="tableData.total"
				></el-pagination>
			</div>
		</div>

		<!-- 添加品牌 -->
		<el-dialog title="添加品牌" customClass="customWidth" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">品牌名称：</span>
				<el-input style="width:50%;" v-model="brandName" placeholder="请输入品牌名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -75px;">品牌关键字：</span>
				<el-input style="width:50%;" type="textarea" :rows="4" v-model="names" placeholder="请输入品牌关键字"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="specificationTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改弹框 -->
		<el-dialog title="修改品牌" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form">
				<el-form-item label="品牌名称：" :label-width="formLabelWidth">
					<el-input v-model="form.brandName" placeholder="请输入品牌名称" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="品牌关键字：" :label-width="formLabelWidth">
					<el-input v-model="form.names" type="textarea" :rows="4" placeholder="请输入品牌关键字" style="width:65%;"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="amendNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
	    data() {
	      return {
				size:10,
				page:1,
        brandId:'',
				brandName:'',
				names:'',
				form:{
					brandId:'',
					brandName:'',
					names:'',
					createTime:''
				},
				formLabelWidth:'200px',
				tableDataLoading:false,
				dialogFormVisible1:false,
				dialogFormVisible:false,
				tableData:[],
			}
		},
		methods: {
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
      // 添加品牌弹框
      addNotice(){
      	this.dialogFormVisible = true
      },
      // 添加品牌
      specificationTo(){
      	if (this.brandName == '') {
      	    this.$message({
      	        title: '提示',
                type: 'error',
      	        duration: 1800,
      	        message: '请输入品牌名称',
      	        type: 'warning'
      	    });
      	    return
      	}
      	if (this.names == '') {
      	    this.$message({
      	        title: '提示',
      	        type: 'error',
      	        duration: 1800,
      	        message: '请输入品牌关键字',
      	        type: 'warning'
      	    });
      	    return
      	}
      	this.$http({
      	  url: this.$http.adornUrl2('/admin/goodsbrand/add_goods_brand'),
      	  method: 'post',
      	  data: this.$http.adornData({
            'keyword':this.brandName,
            'name':this.names,
      	  })
      	}).then(({data}) => {
      		this.dialogFormVisible = false
      	    this.$message({
      	      message: '操作成功',
      	      type: 'success',
      	      duration: 1500,
      	      onClose: () => {
                this.brandName = ''
                this.names = ''
      	        this.dataSelect()
      	      }
      	    })
      	})
      },
      // 修改品牌弹框
      updates(index,rows){
      	this.dialogFormVisible1=true;
      	this.form.brandId = rows.id;
      	this.form.brandName = rows.name;
      	this.form.names=rows.keyword;
      },
      // 修改品牌
      amendNoticeTo(){
      	this.$http({
      	  url: this.$http.adornUrl2('/admin/goodsbrand/edit_goods_brand'),
      	  method: 'post',
      	  data: this.$http.adornData({
            'brand_id':this.form.brandId,
            'name': this.form.brandName,
      	    'keyword': this.form.names,
      	  })
      	}).then(({data}) => {
      		this.dialogFormVisible1 = false
      	    this.$message({
      	      message: '操作成功',
      	      type: 'success',
      	      duration: 1500,
      	      onClose: () => {
      			  this.dataSelect()
      	      }
      	    })
      	})
      },
      // 删除品牌
      deletes(row){
      	this.$confirm(`确定删除此条信息?`, '提示', {
      	  confirmButtonText: '确定',
      	  cancelButtonText: '取消',
      	  type: 'warning'
      	}).then(() => {
      	  this.$http({
      	    url: this.$http.adornUrl2(`/admin/goodsbrand/del_goods_brand?brand_id=${row.id}`),
      	    method: 'get',
      	    params: this.$http.adornParams({
      	    })
      	  }).then(({data}) => {
            if(data.code == 0){
              this.$message({
                message: '删除成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.dataSelect()
                }
              })
            }
      	  })
      	}).catch(() => {})
      },
			// 获取地址数据
			dataSelect () {

			  this.tableDataLoading = true
			  this.$http({
				url: this.$http.adornUrl2('/admin/goodsbrand/goods_brand_list'),
				method: 'get',
				params: this.$http.adornParams({
					'page':this.page,
					'num':this.size
				})
			  }).then(({data}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
			  })
			}
		},
		mounted() {
			this.dataSelect()
		}
	  };
</script>

<style scoped>
.brand-shop-page {
	overflow-x: hidden;
}

.brand-shop-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.brand-shop-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.brand-shop-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.brand-shop-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.brand-shop-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.brand-shop-page__table-card {
	margin-bottom: 0;
}

.brand-shop-page__toolbar {
	display: flex;
	justify-content: flex-end;
	margin-bottom: 12px;
}

.brand-shop-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.brand-shop-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.brand-shop-page >>> .el-table td,
.brand-shop-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.brand-shop-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.brand-shop-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.brand-shop-page >>> .el-input__inner:focus,
.brand-shop-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.customWidth {
	width: 80% !important;
}
</style>
