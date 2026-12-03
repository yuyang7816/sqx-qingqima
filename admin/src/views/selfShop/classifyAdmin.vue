<template>
	<div class="classify-admin-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">自营商城</span>
			<h1 class="classify-admin-page__title">商品分类</h1>
			<p class="classify-admin-page__desc">管理商品一级与二级分类，支持添加、修改、删除及图标与排序配置</p>
		</div>

		<div class="nf-filter-card">
			<div class="classify-admin-page__filter-header">快捷操作</div>
			<div class="classify-admin-page__filter-body">
				<div class="classify-admin-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="dataSelect">刷新</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card classify-admin-page__table-card">
			<div class="classify-admin-page__toolbar">
				<el-button
					size="small"
					type="primary"
					icon="document"
					:disabled="!isAuth('classifyAdmin:add')"
					@click="addNotice"
				>添加分类</el-button>
			</div>
			<el-table
				v-loading="tableDataLoading"
				:data="typeDatas"
				row-key="id"
				:tree-props="{ children: 'children' }"
				stripe
			>
				<el-table-column prop="id" label="编号" width="80"></el-table-column>
				<el-table-column prop="img" label="图片">
					<template slot-scope="scope">
						<img
							class="classify-admin-page__thumb"
							:src="scope.row.image"
							alt=""
							width="40"
							height="40"
						>
					</template>
				</el-table-column>
				<el-table-column prop="name" label="名称"></el-table-column>
				<el-table-column prop="weigh" label="排序号"></el-table-column>
				<el-table-column prop="createtime" label="创建时间"></el-table-column>
				<el-table-column label="操作" width="180">
					<template slot-scope="scope">
						<el-button
							size="mini"
							type="primary"
							:disabled="!isAuth('classifyAdmin:update')"
							@click="updates(scope.$index, scope.row)"
						>修改</el-button>
						<el-button
							size="mini"
							type="danger"
							:disabled="!isAuth('classifyAdmin:delete')"
							@click="deletes(scope.row)"
						>删除</el-button>
					</template>
				</el-table-column>
			</el-table>
		</div>

		<!-- 添加分类 -->
		<el-dialog title="添加分类" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选择分类：</span>
				<el-select v-model="parentIdnum" placeholder="请选择分类" style="width:50%;">
					<el-option v-for="item in classnum" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;" v-if="parentIdnum==2">
				<span style="width: 200px;display: inline-block;text-align: right;">上级分类：</span>
				<el-cascader style="width:50%;" v-model="value" :options="classDatas" :show-all-levels="false"
					:change-on-select="true" :props="{ expandTrigger: 'hover' }" @change="handleChange">
				</el-cascader>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">分类名称：</span>
				<el-input style="width:50%;" v-model="name" placeholder="请输入分类名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序号：</span>
				<el-input style="width:50%;" v-model="sort" placeholder="请输入排序号"></el-input>
			</div>
			<div style="margin-bottom: 10px;display:flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">分类图标：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="img" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="img" :src="img" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改分类 -->
		<el-dialog title="修改分类" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form">
				<el-form-item label="分类名称：" :label-width="formLabelWidth">
					<el-input v-model="form.name" style="width:65%;" placeholder="请输入分类名称"></el-input>
				</el-form-item>
				<el-form-item label="排序号：" :label-width="formLabelWidth">
					<el-input v-model="form.sort" style="width:65%;" placeholder="请输入排序号"></el-input>
				</el-form-item>
				<el-form-item label="图标：" :label-width="formLabelWidth">
					<div
						style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="form.img"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="handleAvatarSuccess2">
							<img v-if="form.img" :src="form.img" class="avatar"
								style="border-radius: 6px;width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon"></i>
						</el-upload>
					</div>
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
				size: 5,
				page: 1,
				name: '',
				sort: '',
				img: '',
				classn: '',
				value: [],
				parentId: 0,
				parentIdnum: '',
				form: {
					id: '',
					name: '',
					img: '',
					parentId: '',
					sort: ''
				},
				classnum: [{
						value: '1',
						label: '一级分类'
					},
					{
						value: '2',
						label: '二级分类'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible: false,
				typeDatas: [],
				classDatas: []
			}
		},
		methods: {
			// 图标上传
			handleAvatarSuccess(file) {
				this.img = file.data;
			},
			// 图标上传
			handleAvatarSuccess2(file) {
				this.form.img = file.data;
			},
			handleChange(value) {
				this.value.forEach(element => {
					this.parentId = element;
				});
			},
			// 添加分类弹框
			addNotice() {
				this.dialogFormVisible = true
				this.classSelect()
			},
			// 添加分类
			releasNoticeTo() {
				if (this.name == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入分类名称',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl2('/admin/goodscate/add_goods_cate'),
					method: 'post',
					data: this.$http.adornData({
						'parentId': this.parentId,
						'name': this.name,
						'img': this.img,
						'sort': this.sort,
						'level': this.parentIdnum
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.name = ''
							this.img = ''
							this.parentId = 0
							this.parentIdnum = ''
							this.dataSelect()
						}
					})
				})
			},
			// 修改弹框
			updates(index, rows) {
				console.log(rows);
				this.dialogFormVisible1 = true;
				this.form.id = rows.id;
				this.form.name = rows.name;
				this.form.parentId = rows.up_id;
				this.form.sort = rows.weigh;
				this.form.createAt = rows.createtime;
				this.form.img = rows.image
			},
			// 修改商品类别
			amendNoticeTo() {
				this.$http({
					url: this.$http.adornUrl2('/admin/goodscate/edit_goods_cate'),
					method: 'post',
					data: this.$http.adornData({
						'cate_id': this.form.id,
						'name': this.form.name,
						'img': this.form.img,
						'sort': this.form.sort

					})
				}).then(({
					data
				}) => {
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
			// 删除分类
			deletes(row) {
				if (row.children == null || row.children.length == 0) {
					this.$confirm(`确定删除此条信息?`, '提示', {
						confirmButtonText: '确定',
						cancelButtonText: '取消',
						type: 'warning'
					}).then(() => {
						this.$http({
							url: this.$http.adornUrl2('/admin/goodscate/del_goods_cate'),
							method: 'get',
							params: this.$http.adornParams({
								'cate_id': row.id
							})
						}).then(({
							data
						}) => {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						})
					}).catch(() => {})
				} else {
					this.$message({
						message: '请先删除二级分类',
						type: 'error',
						duration: 1500,
					})
					return
				}
			},
			// 获取分类数据
			classSelect() {
				this.tableDataLoading = true
				this.classDatas = []
				this.$http({
					url: this.$http.adornUrl2('/admin/goodscate/up_cates'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					returnData.forEach(res => {
						let data = {
							value: res.id,
							label: res.name
						}
						this.classDatas.push(data)
					})

				})
			},
			// 获取分类数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl2('/admin/goodscate/goods_cate_list'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.typeDatas = returnData
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.classify-admin-page {
	overflow-x: hidden;
}

.classify-admin-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.classify-admin-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.classify-admin-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.classify-admin-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.classify-admin-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.classify-admin-page__table-card {
	margin-bottom: 0;
}

.classify-admin-page__toolbar {
	display: flex;
	justify-content: flex-end;
	margin-bottom: 12px;
}

.classify-admin-page__thumb {
	object-fit: cover;
	border-radius: 4px;
}

.classify-admin-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.classify-admin-page >>> .el-table td,
.classify-admin-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.classify-admin-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.classify-admin-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.classify-admin-page >>> .el-input__inner:focus,
.classify-admin-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}
</style>
