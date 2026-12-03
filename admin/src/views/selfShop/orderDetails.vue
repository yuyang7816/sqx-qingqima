<template>
	<div class="order-details-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">订单中心</span>
			<h1 class="order-details-page__title">订单详情</h1>
			<p class="order-details-page__desc">查看订单状态、支付与预约信息，以及关联台球馆商品详情</p>
		</div>

		<div class="nf-filter-card">
			<div class="order-details-page__filter-header">操作</div>
			<div class="order-details-page__filter-body">
				<div class="order-details-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回列表</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card order-details-page__detail-card">
			<div class="order-details-page__section">
				<div class="order-details-page__section-title">订单信息</div>
				<div class="order-details-page__detail-grid">
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">订单号</span>
						<span class="order-details-page__detail-value order-details-page__detail-value--brand">{{ tableData.ordersNo }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">订单备注</span>
						<span class="order-details-page__detail-value order-details-page__detail-value--brand">{{ tableData.remark ? tableData.remark : '未填写' }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">订单状态</span>
						<span class="order-details-page__detail-value">
							<span v-if="tableData.status == 1" class="order-details-page__status">待支付</span>
							<span v-if="tableData.status == 2" class="order-details-page__status">待使用</span>
							<span v-if="tableData.status == 3" class="order-details-page__status">使用中</span>
							<span v-if="tableData.status == 4" class="order-details-page__status">已完成</span>
							<span v-if="tableData.status == 5" class="order-details-page__status">已取消</span>
							<span v-if="tableData.status == 6" class="order-details-page__status">待评价</span>
							<span v-if="tableData.status == 7" class="order-details-page__status">已退款</span>
							<span v-if="tableData.status == 8" class="order-details-page__status">
								已失效
								<span class="order-details-page__detail-value--brand">（失效时间：{{ tableData.expired_time | formatDate }}）</span>
							</span>
						</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">支付方式</span>
						<span class="order-details-page__detail-value">
							<span v-if="tableData.payWay === 1" class="order-details-page__status">微信</span>
							<span v-if="tableData.payWay === 2" class="order-details-page__status">支付宝</span>
							<span v-if="tableData.payWay === 3" class="order-details-page__status">零钱</span>
						</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">创建时间</span>
						<span class="order-details-page__detail-value">{{ tableData.createTime }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">付款时间</span>
						<span class="order-details-page__detail-value">{{ tableData.payTime ? tableData.payTime : '未付款' }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">预留姓名</span>
						<span class="order-details-page__detail-value">{{ tableData.userName }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">预留电话</span>
						<span class="order-details-page__detail-value">{{ tableData.phone ? tableData.phone : '未填写' }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">续单时长</span>
						<span class="order-details-page__detail-value">{{ tableData.addHour }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">续单金额</span>
						<span class="order-details-page__detail-value">{{ tableData.addPayMoney }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">开始时间</span>
						<span class="order-details-page__detail-value">{{ tableData.startTime }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">结束时间</span>
						<span class="order-details-page__detail-value">{{ tableData.endTime }}</span>
					</div>
					<div class="order-details-page__detail-row order-details-page__detail-row--full">
						<span class="order-details-page__detail-label">过期时间</span>
						<span class="order-details-page__detail-value">{{ tableData.expired_time }}</span>
					</div>
				</div>
			</div>
		</div>

		<div class="nf-table-card order-details-page__detail-card">
			<div class="order-details-page__section">
				<div class="order-details-page__section-title">商品信息</div>
				<div class="order-details-page__detail-grid">
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">所属台球馆</span>
						<span class="order-details-page__detail-value">{{ tableData.tearoom ? tableData.tearoom.tearoomName : '-' }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">台球馆名称</span>
						<span class="order-details-page__detail-value">{{ tableData.goodsName }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">订单价格</span>
						<span class="order-details-page__detail-value">{{ tableData.payMoney != null ? tableData.payMoney : '未付款' }}</span>
					</div>
					<div class="order-details-page__detail-row">
						<span class="order-details-page__detail-label">台球馆图片</span>
						<div class="order-details-page__detail-value">
							<img
								v-if="tableData.goodsCoverImage"
								class="order-details-page__detail-img"
								:src="tableData.goodsCoverImage"
								width="60"
								height="60"
								alt="台球馆图片"
							>
							<span v-else class="order-details-page__detail-empty">暂无</span>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				expressName: '',
				expressNumber: '',
				orderName: '',
				orderNumber: '',
				dialogFormVisible: false,
				dialogVisible: false,
				tableData: {},
				discussData: {},
				wuliuDate: {},
				kdName: '快递单号',
				reverse: true,
				order_id: '',
			}
		},
		filters: {
			formatDate: function(value) {
				let date = new Date(value / 1000000);
				let y = date.getFullYear();
				let MM = date.getMonth() + 1;
				MM = MM < 10 ? ('0' + MM) : MM;
				let d = date.getDate();
				d = d < 10 ? ('0' + d) : d;
				let h = date.getHours();
				h = h < 10 ? ('0' + h) : h;
				let m = date.getMinutes();
				m = m < 10 ? ('0' + m) : m;
				let s = date.getSeconds();
				s = s < 10 ? ('0' + s) : s;
				return y + '-' + MM + '-' + d + ' ' + h + ':' + m + ':' + s;
			}
		},
		methods: {
			prev() {
				this.$router.back()
			},
			dataSelect() {
				let id = this.$route.query.ordersNo
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'ordersNo': id
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
					this.order_id = data.data.id
				})
			},
		},
		activated() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.order-details-page {
	overflow-x: hidden;
}

.order-details-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.order-details-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.order-details-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.order-details-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.order-details-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.order-details-page__detail-card {
	margin-bottom: 12px;
}

.order-details-page__detail-card:last-of-type {
	margin-bottom: 0;
}

.order-details-page__section-title {
	margin-bottom: 12px;
	padding-left: 10px;
	font-size: 15px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
	border-left: 3px solid var(--nf-brand, #ff3530);
}

.order-details-page__detail-grid {
	display: grid;
	grid-template-columns: repeat(2, minmax(0, 1fr));
	gap: 0 24px;
}

.order-details-page__detail-row {
	display: flex;
	align-items: flex-start;
	gap: 12px;
	padding: 12px 0;
	border-bottom: 1px solid var(--nf-border, #e8eaed);
	min-width: 0;
}

.order-details-page__detail-row--full {
	grid-column: 1 / -1;
}

.order-details-page__detail-row:last-child,
.order-details-page__detail-grid > .order-details-page__detail-row:nth-last-child(-n+2):nth-child(odd):last-child {
	border-bottom: none;
}

.order-details-page__detail-label {
	flex-shrink: 0;
	width: 120px;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.6;
}

.order-details-page__detail-value {
	flex: 1;
	min-width: 0;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	line-height: 1.6;
	word-break: break-all;
}

.order-details-page__detail-value--brand {
	color: var(--nf-brand, #ff3530);
	font-weight: 500;
}

.order-details-page__status {
	color: var(--nf-brand, #ff3530);
	font-weight: 500;
}

.order-details-page__detail-empty {
	color: var(--nf-text-sub, #909399);
}

.order-details-page__detail-img {
	width: 60px;
	height: 60px;
	border-radius: 6px;
	object-fit: cover;
	border: 1px solid var(--nf-border, #e8eaed);
	background: #fafbfc;
}

@media (max-width: 768px) {
	.order-details-page__detail-grid {
		grid-template-columns: 1fr;
	}

	.order-details-page__detail-row {
		border-bottom: 1px solid var(--nf-border, #e8eaed);
	}

	.order-details-page__detail-row:last-child {
		border-bottom: none;
	}
}
</style>
