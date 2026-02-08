<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>公务预约详情</title>
    <style>
        :root {
            --primary-color: #165DFF;
            --secondary-color: #4080FF;
            --neutral-color: #F5F7FA;
            --text-color: #333333;
            --border-color: #E5E6EB;
            --success-color: #00B42A;
            --warning-color: #FF7D00;
            --danger-color: #F53F3F;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Helvetica Neue', Arial, sans-serif;
            color: var(--text-color);
            background-color: #F7F8FA;
            padding: 20px;
            max-width: 1200px;
            margin: 0 auto;
        }

        .container {
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
            padding: 24px;
            margin-top: 20px;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 24px;
            border-bottom: 1px solid var(--border-color);
            padding-bottom: 16px;
        }

        .header h1 {
            font-size: 24px;
            font-weight: 500;
            color: var(--primary-color);
        }

        .back-btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            background-color: var(--primary-color);
            color: white;
            border: none;
            border-radius: 4px;
            padding: 8px 16px;
            text-decoration: none;
            font-size: 14px;
            transition: background-color 0.3s;
        }

        .back-btn:hover {
            background-color: var(--secondary-color);
        }

        .back-btn i {
            margin-right: 8px;
        }

        .detail-card {
            width: 100%;
            background-color: white;
            border-radius: 8px;
            overflow: hidden;
            margin-bottom: 24px;
        }

        .detail-table {
            width: 100%;
            border-collapse: collapse;
        }

        .detail-table th, .detail-table td {
            padding: 16px;
            border-bottom: 1px solid var(--border-color);
        }

        .detail-table th {
            background-color: var(--neutral-color);
            text-align: right;
            width: 20%;
            font-weight: 500;
            color: #606266;
        }

        .detail-table td {
            text-align: left;
        }

        .status-badge {
            display: inline-block;
            padding: 2px 8px;
            border-radius: 4px;
            font-size: 12px;
            font-weight: 500;
        }

        .status-badge.pending {
            background-color: rgba(255, 125, 0, 0.1);
            color: var(--warning-color);
        }

        .status-badge.approved {
            background-color: rgba(0, 180, 42, 0.1);
            color: var(--success-color);
        }

        .status-badge.rejected {
            background-color: rgba(245, 63, 63, 0.1);
            color: var(--danger-color);
        }

        .companions-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 16px;
        }

        .companions-table th, .companions-table td {
            padding: 12px;
            border: 1px solid var(--border-color);
            text-align: center;
        }

        .companions-table th {
            background-color: var(--neutral-color);
            font-weight: 500;
            color: #606266;
        }

        .no-data {
            text-align: center;
            padding: 20px;
            color: #999;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h1>公务预约详情</h1>
        <a href="${pageContext.request.contextPath}/platform/officialAppointment/officialAppointmentManage.jsp" class="back-btn">
            <i class="fa fa-arrow-left"></i>返回列表
        </a>
    </div>

    <div class="detail-card">
        <table class="detail-table">
            <tr>
                <th>预约 ID</th>
                <td>${appointment.appointmentId}</td>
            </tr>
            <tr>
                <th>申请人姓名</th>
                <td>${appointment.applicantName}</td>
            </tr>
            <tr>
                <th>申请人身份证号</th>
                <td>${appointment.idCard}</td>
            </tr>
            <tr>
                <th>所在单位</th>
                <td>${appointment.unit}</td>
            </tr>
            <tr>
                <th>联系电话</th>
                <td>${appointment.phone}</td>
            </tr>
            <tr>
                <th>预约校区</th>
                <td>${appointment.campus}</td>
            </tr>
            <tr>
                <th>预约日期</th>
                <td>${appointmentDateStr}</td>
            </tr>
            <tr>
                <th>进校时间</th>
                <td>${appointment.entryTime}</td>
            </tr>
            <tr>
                <th>离校时间</th>
                <td>${appointment.exitTime}</td>
            </tr>
            <tr>
                <th>申请日期</th>
                <td>${applyDateStr}</td>
            </tr>
            <tr>
                <th>审核状态</th>
                <td>
                    <span class="status-badge ${statusClass}">${statusText}</span>
                </td>
            </tr>
            <tr>
                <th>访客人数</th>
                <td>${appointment.visitorCount}</td>
            </tr>
            <tr>
                <th>公务访问部门</th>
                <td>${appointment.officialDepartment}</td>
            </tr>
            <tr>
                <th>接待人</th>
                <td>${appointment.officialHost}</td>
            </tr>
            <tr>
                <th>公务事由</th>
                <td>${appointment.officialReason}</td>
            </tr>
            <tr>
                <th>车辆信息</th>
                <td>${appointment.vehicleInfo}</td>
            </tr>
            <tr>
                <th>交通方式</th>
                <td>${appointment.transport}</td>
            </tr>
        </table>
    </div>

    <div class="detail-card">
        <h2 style="font-size: 18px; font-weight: 500; margin-bottom: 16px; color: var(--primary-color);">随行人员信息</h2>
        <div>${companionsInfo}</div>
    </div>
</div>
</body>
</html>