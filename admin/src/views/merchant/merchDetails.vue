<template>
	<div class="merch-details-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">商家管理</span>
			<h1 class="merch-details-page__title">审核详情</h1>
			<p class="merch-details-page__desc">查看商家入驻申请的店铺、主体与经营者信息，支持审核处理</p>
		</div>

		<div class="nf-filter-card">
			<div class="merch-details-page__filter-header">操作</div>
			<div class="merch-details-page__filter-body">
				<div class="merch-details-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回列表</el-button>
					<el-button
						v-if="tableData.status == 1"
						size="small"
						type="primary"
						icon="el-icon-edit-outline"
						@click="dispose()"
					>处理</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card merch-details-page__detail-card">
			<div class="merch-details-page__section">
				<div class="merch-details-page__section-title">店铺信息</div>
				<div class="merch-details-page__detail-grid">
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">店铺名称</span>
						<span class="merch-details-page__detail-value">{{ tableData.store_name }}</span>
					</div>
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">店铺负责人</span>
						<span class="merch-details-page__detail-value">{{ tableData.name }}</span>
					</div>
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">负责人电话</span>
						<span class="merch-details-page__detail-value">{{ tableData.phone }}</span>
					</div>
					<div class="merch-details-page__detail-row merch-details-page__detail-row--full">
						<span class="merch-details-page__detail-label">店铺地址</span>
						<span class="merch-details-page__detail-value">{{ tableData.store_address }}</span>
					</div>
				</div>
			</div>
		</div>

		<div class="nf-table-card merch-details-page__detail-card" v-if="tableData.store_type > 1">
			<div class="merch-details-page__section">
				<div class="merch-details-page__section-title">主体信息</div>
				<div class="merch-details-page__detail-grid">
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">营业执照编号</span>
						<span class="merch-details-page__detail-value">{{ tableData.id_card }}</span>
					</div>
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">公司注册地址省</span>
						<span class="merch-details-page__detail-value">{{ tableData.store_address }}</span>
					</div>
					<div class="merch-details-page__detail-row merch-details-page__detail-row--full">
						<span class="merch-details-page__detail-label">营业执照照片</span>
						<div class="merch-details-page__detail-value">
							<img
								v-if="tableData.company_license_img"
								class="merch-details-page__detail-img"
								:src="tableData.company_license_img"
								alt="营业执照照片"
							>
							<span v-else class="merch-details-page__detail-empty">暂无</span>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div class="nf-table-card merch-details-page__detail-card">
			<div class="merch-details-page__section">
				<div class="merch-details-page__section-title">经营者信息</div>
				<div class="merch-details-page__detail-grid">
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">经营者姓名</span>
						<span class="merch-details-page__detail-value">{{ tableData.name }}</span>
					</div>
					<div class="merch-details-page__detail-row">
						<span class="merch-details-page__detail-label">身份证号码</span>
						<span class="merch-details-page__detail-value">{{ tableData.id_card }}</span>
					</div>
					<div class="merch-details-page__detail-row merch-details-page__detail-row--full">
						<span class="merch-details-page__detail-label">证件照片</span>
						<div class="merch-details-page__detail-value merch-details-page__img-group">
							<img
								v-if="tableData.card_fount"
								class="merch-details-page__detail-img"
								:src="tableData.card_fount"
								alt="证件正面"
							>
							<img
								v-if="tableData.card_back"
								class="merch-details-page__detail-img"
								:src="tableData.card_back"
								alt="证件反面"
							>
							<span
								v-if="!tableData.card_fount && !tableData.card_back"
								class="merch-details-page__detail-empty"
							>暂无</span>
						</div>
					</div>
					<div class="merch-details-page__detail-row merch-details-page__detail-row--full">
						<span class="merch-details-page__detail-label">手持证件照</span>
						<div class="merch-details-page__detail-value">
							<img
								v-if="tableData.business_license"
								class="merch-details-page__detail-img"
								:src="tableData.business_license"
								alt="手持证件照"
							>
							<span v-else class="merch-details-page__detail-empty">暂无</span>
						</div>
					</div>
				</div>
			</div>
		</div>

		<el-dialog title="处理审核" :visible.sync="dialogFormVisible" center>
			<div class="merch-details-page__dialog-row">
				<span class="merch-details-page__dialog-label">入驻处理：</span>
				<el-radio-group v-model="status" @change="statusChange">
					<el-radio :label="2">同意入驻</el-radio>
					<el-radio :label="3">拒绝入驻</el-radio>
				</el-radio-group>
			</div>
			<div class="merch-details-page__dialog-row" v-if="!isshow">
				<span class="merch-details-page__dialog-label merch-details-page__dialog-label--top">拒绝理由：</span>
				<el-input
					class="merch-details-page__dialog-textarea"
					type="textarea"
					:rows="4"
					v-model="refundReason"
					placeholder="请输入拒绝理由"
				></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="disposeNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				status: 2,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				isshow: true,
				auditYears: '',
				refundReason: '',
				tableDataLoading: true,
				dialogFormVisible: false,
				tableData: {},
			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 团长跳转详情页
			handleSizeChange(val) {
				this.size = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			// select自动选择
			selectTrigger() {
				this.dataSelect()
			},
			// 查询
			select() {
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.companyName = ''
				this.legalPhone = ''
				this.storeType = 0
				this.dataSelect()
			},
			// 是否入驻
			statusChange(val) {
				if (val == 2) {
					this.isshow = true
					this.status = 2
					this.refundReason = '同意'
				} else {
					this.isshow = false
					this.status = 3
					this.refundReason = ''
				}
			},
			// 处理弹框
			dispose() {
				this.isshow = true
				this.refundReason = '同意'
				this.dialogFormVisible = true
			},
			disposeNoticeTo() {
				if (this.refundReason == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入拒绝理由',
						type: 'warning'
					});
					return
				}
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl2('/admin/storecomplain/handle_settle_in'),
					method: 'post',
					params: this.$http.adornParams({
						'merchant_apply_id': id,
						'status': this.status,
						'refund_reason': this.refundReason,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '提交成功',
							type: 'success',
							duration: 1500,
						})
						this.dialogFormVisible = false
						this.status = 2
						this.refundReason = ''
						this.$router.replace({
							name: 'merchantEnter'
						})
					}
				})
			},
			// 获取数据列表
			dataSelect() {
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl2('/admin/storecomplain/settle_in_info'),
					method: 'get',
					params: this.$http.adornParams({
						'merchant_apply_id': id,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			}
		},
		activated() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.merch-details-page {
	overflow-x: hidden;
}

.merch-details-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.merch-details-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.merch-details-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.merch-details-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.merch-details-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.merch-details-page__detail-card {
	margin-bottom: 12px;
}

.merch-details-page__detail-card:last-of-type {
	margin-bottom: 0;
}

.merch-details-page__section-title {
	margin-bottom: 12px;
	padding-left: 10px;
	font-size: 15px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
	border-left: 3px solid var(--nf-brand, #ff3530);
}

.merch-details-page__detail-grid {
	display: grid;
	grid-template-columns: repeat(2, minmax(0, 1fr));
	gap: 0 24px;
}

.merch-details-page__detail-row {
	display: flex;
	align-items: flex-start;
	gap: 12px;
	padding: 12px 0;
	border-bottom: 1px solid var(--nf-border, #e8eaed);
	min-width: 0;
}

.merch-details-page__detail-row--full {
	grid-column: 1 / -1;
}

.merch-details-page__detail-row:last-child,
.merch-details-page__detail-grid > .merch-details-page__detail-row:nth-last-child(-n+2):nth-child(odd):last-child {
	border-bottom: none;
}

.merch-details-page__detail-label {
	flex-shrink: 0;
	width: 120px;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.6;
}

.merch-details-page__detail-value {
	flex: 1;
	min-width: 0;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	line-height: 1.6;
	word-break: break-all;
}

.merch-details-page__detail-empty {
	color: var(--nf-text-sub, #909399);
}

.merch-details-page__img-group {
	display: flex;
	flex-wrap: wrap;
	gap: 12px;
}

.merch-details-page__detail-img {
	width: 148px;
	height: 148px;
	border-radius: 6px;
	object-fit: cover;
	border: 1px solid var(--nf-border, #e8eaed);
	background: #fafbfc;
}

.merch-details-page__dialog-row {
	display: flex;
	align-items: center;
	gap: 12px;
	margin-bottom: 10px;
}

.merch-details-page__dialog-label {
	flex-shrink: 0;
	width: 120px;
	text-align: right;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	line-height: 32px;
}

.merch-details-page__dialog-label--top {
	align-self: flex-start;
	line-height: 32px;
}

.merch-details-page__dialog-textarea {
	flex: 1;
	max-width: 480px;
}

.merch-details-page >>> .el-input__inner:focus,
.merch-details-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.merch-details-page >>> .el-radio__input.is-checked .el-radio__inner {
	border-color: var(--nf-brand, #ff3530);
	background: var(--nf-brand, #ff3530);
}

.merch-details-page >>> .el-radio__input.is-checked + .el-radio__label {
	color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.merch-details-page__detail-grid {
		grid-template-columns: 1fr;
	}

	.merch-details-page__detail-row {
		border-bottom: 1px solid var(--nf-border, #e8eaed);
	}

	.merch-details-page__detail-row:last-child {
		border-bottom: none;
	}
}
</style>
