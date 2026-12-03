<template>
	<div class="vip-privilege-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">会员管理</span>
			<h1 class="vip-privilege-page__title">会员特权</h1>
			<p class="vip-privilege-page__desc">管理会员特权配置，支持特权图片、名称与排序维护</p>
		</div>

		<div class="nf-filter-card">
			<div class="vip-privilege-page__filter-header">列表操作</div>
			<div class="vip-privilege-page__filter-body">
				<div class="vip-privilege-page__filter-actions">
					<el-button
						size="small"
						type="primary"
						icon="el-icon-plus"
						:disabled="!isAuth('bannerList:add')"
						@click="addNotice"
					>添加会员特权</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card vip-privilege-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column fixed prop="memberId" label="编号" width="50">
				</el-table-column>
				<el-table-column prop="memberImg" label="图片">
					<template slot-scope="scope">
						<img
							v-if="scope.row.memberImg"
							:src="scope.row.memberImg"
							class="vip-privilege-page__thumb"
							width="60"
							height="60"
						/>
						<span v-else class="vip-privilege-page__no-img">暂无图片</span>
					</template>
				</el-table-column>
				<el-table-column prop="memberName" label="特权名称">
				</el-table-column>
				<el-table-column prop="sort" label="排序">
				</el-table-column>
				<el-table-column label="操作" width="180">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('bannerList:update')"
							@click="amendBanner(scope.$index, scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('bannerList:delete')"
							@click="deletes(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="vip-privilege-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</div>

		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div class="vip-privilege-page__form-row">
				<span class="vip-privilege-page__form-label">图片：</span>
				<div class="vip-privilege-page__upload-box">
					<el-upload class="avatar-uploader" v-model="memberImg" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar vip-privilege-page__upload-preview" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div class="vip-privilege-page__form-row">
				<span class="vip-privilege-page__form-label">名称：</span>
				<el-input class="vip-privilege-page__form-input" v-model="memberName" placeholder="请输入名称"></el-input>
			</div>
			<div class="vip-privilege-page__form-row">
				<span class="vip-privilege-page__form-label">排序：</span>
				<el-input class="vip-privilege-page__form-input" v-model="sort" placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				tableDataLoading: true,
				dialogFormVisible: false,
				tableData: [],
				memberName: '',
				memberImg: '',
				memberId: '',
				sort: '',
				title: '添加'
			}
		},
		methods: {
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('member/selectMemberPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			//上传成功
			handleAvatarSuccess(file) {
				this.memberImg = file.data
			},
			addNotice() {
				this.dialogFormVisible = true
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			// 添加banner图
			addNoticeTo() {
				if (this.memberImg == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传图片',
						type: 'warning'
					});
					return
				}
				if (this.memberName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入名称',
						type: 'warning'
					});
					return
				}
				this.classify = 1
				if (this.title == '添加') {
					var url = 'member/insertMember'
				} else {
					var url = 'member/updateMember'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'memberImg': this.memberImg,
						'memberId': this.memberId,
						'memberName': this.memberName,
						'sort': this.sort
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
							this.memberImg = ''
							this.memberId = ''
							this.memberName = ''
							this.sort = ''
							this.title = '添加'
							this.dataSelect()
						}
					})
				})
			},
			// 修改
			amendBanner(index, rows, a) {
				if (a == 1) {
					this.pl = 1
				} else {
					this.pl = 0
				}
				this.dialogFormVisible = true
				this.id = rows.id
				this.memberImg = rows.memberImg
				this.memberId = rows.memberId
				this.sort = rows.sort
				this.memberName = rows.memberName
				this.title = '修改'
			},
			// 修改
			amendNoticeTo() {
				this.$http({
					url: this.$http.adornUrl(
						`?memberId=${this.memberId}&memberImg=${this.memberImg}&sort=${this.sort}&memberName=${this.memberName}`
						),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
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
			//删除一级
			deletes(row) {
				let delid = row.memberId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`member/deleteMemberById/?memberId=${delid}`),
						method: 'post',
						data: this.$http.adornData({})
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
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.vip-privilege-page {
	overflow-x: hidden;
}

.vip-privilege-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.vip-privilege-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.vip-privilege-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.vip-privilege-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.vip-privilege-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.vip-privilege-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.vip-privilege-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.vip-privilege-page__thumb {
	border-radius: 6px;
	object-fit: cover;
	vertical-align: middle;
}

.vip-privilege-page__no-img {
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
}

.vip-privilege-page__form-row {
	margin-bottom: 12px;
	display: flex;
	align-items: flex-start;
}

.vip-privilege-page__form-label {
	width: 200px;
	display: inline-block;
	text-align: right;
	padding-top: 8px;
	flex-shrink: 0;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
}

.vip-privilege-page__form-input {
	width: 50%;
}

.vip-privilege-page__upload-box {
	width: 148px;
	height: 148px;
	border: 1px dashed var(--nf-border, #c0ccda);
	border-radius: 6px;
	text-align: center;
	line-height: 148px;
	overflow: hidden;
}

.vip-privilege-page__upload-preview {
	border-radius: 6px;
	width: 148px;
	height: 148px;
	object-fit: cover;
}

.vip-privilege-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.vip-privilege-page >>> .el-table td,
.vip-privilege-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.vip-privilege-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.vip-privilege-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.vip-privilege-page >>> .el-input__inner:focus,
.vip-privilege-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.vip-privilege-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.vip-privilege-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}

	.vip-privilege-page__form-row {
		flex-direction: column;
	}

	.vip-privilege-page__form-label {
		width: auto;
		text-align: left;
		padding-top: 0;
		margin-bottom: 6px;
	}

	.vip-privilege-page__form-input {
		width: 100%;
	}
}
</style>
