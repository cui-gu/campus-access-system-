document.addEventListener('DOMContentLoaded', function() {
    const companionsContainer = document.getElementById('companionsContainer');
    const addCompanionBtn = document.getElementById('addCompanion');
    const visitorCountInput = document.getElementById('visitorCount');
    const appointmentForm = document.getElementById('appointmentForm');
    let companionCount = 0;

    // 初始化显示
    updateCompanionCountDisplay();

    // 添加随行人员按钮事件
    addCompanionBtn.addEventListener('click', function() {
        const companionForm = createCompanionForm(companionCount);
        companionsContainer.appendChild(companionForm);
        companionCount++;
        updateCounters();
    });

    // 删除随行人员事件
    companionsContainer.addEventListener('click', function(e) {
        if (e.target.classList.contains('remove-companion')) {
            e.target.closest('.companion-form').remove();
            reindexCompanions();
            updateCounters();
        }
    });

    // 创建随行人员表单
    // 找到创建随行人员表单的函数，替换为以下代码
    function createCompanionForm(index) {
        const form = document.createElement('div');
        form.className = 'companion-form mb-4 p-4 border border-neutral-200 rounded-lg'; // 与系统卡片风格一致
        form.innerHTML = `
        <!-- 姓名 -->
        <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center mb-3">
            <label class="md:col-span-3 text-neutral-600 font-medium">姓名</label>
            <div class="md:col-span-9">
                <input type="text" 
                       class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus" 
                       name="companion[${index}][name]" 
                       required>
            </div>
        </div>

        <!-- 身份证号 -->
        <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center mb-3">
            <label class="md:col-span-3 text-neutral-600 font-medium">身份证号</label>
            <div class="md:col-span-9">
                <input type="text" 
                       class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus" 
                       name="companion[${index}][idCard]" 
                       required>
                <small class="text-danger text-sm mt-1 hidden id-card-error">请输入有效的身份证号码</small>
            </div>
        </div>

        <!-- 手机号 -->
        <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center mb-3">
            <label class="md:col-span-3 text-neutral-600 font-medium">手机号</label>
            <div class="md:col-span-9">
                <input type="tel" 
                       class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus" 
                       name="companion[${index}][phone]" 
                       required>
                <small class="text-danger text-sm mt-1 hidden phone-error">请输入有效的手机号码</small>
            </div>
        </div>

        <!-- 删除按钮 -->
        <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
            <div class="md:col-span-3"></div> <!-- 对齐标签列 -->
            <div class="md:col-span-9">
                <button type="button" 
                        class="btn btn-sm btn-danger mt-2 remove-companion">
                    <i class="fa fa-trash mr-1"></i> 删除
                </button>
            </div>
        </div>
    `;

        // 绑定验证事件（与之前逻辑一致）
        const cIdCardInput = form.querySelector('[name$="[idCard]"]');
        const cPhoneInput = form.querySelector('[name$="[phone]"]');
        cIdCardInput.addEventListener('blur', validateIdCard);
        cPhoneInput.addEventListener('blur', validatePhone);

        return form;
    }

    // 重新编号随行人员表单
    function reindexCompanions() {
        const forms = document.querySelectorAll('.companion-form');
        forms.forEach((form, index) => {
            const inputs = form.querySelectorAll('input, textarea');
            inputs.forEach(input => {
                const oldName = input.name;
                const newName = oldName.replace(/\[(\d+)\]/, `[${index}]`);
                input.name = newName;
            });
        });
        companionCount = forms.length;
    }

    // 更新计数器和显示
    function updateCounters() {
        const companionCount = document.querySelectorAll('.companion-form').length;
        visitorCountInput.value = companionCount + 1; // 总人数=随行人数+申请人
        document.getElementById('companionCount').value = companionCount;
        updateCompanionCountDisplay();
    }

    // 更新显示文本
    function updateCompanionCountDisplay() {
        const companionCount = document.querySelectorAll('.companion-form').length;
        const display = document.getElementById('companionCountDisplay');
        if (display) {
            display.textContent = `当前随行人员数量: ${companionCount}（总人数: ${visitorCountInput.value}）`;
        }
    }

    // 身份证验证
    function validateIdCard(event) {
        const input = event.target;
        const idCard = input.value.trim();
        const errorElement = input.closest('.form-group').querySelector('.id-card-error');
        const pattern = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[\dXx]$/;

        if (errorElement) {
            errorElement.style.display = pattern.test(idCard) ? 'none' : 'block';
        }
        input.classList.toggle('is-invalid', !pattern.test(idCard));
        return pattern.test(idCard);
    }

    // 手机号验证
    function validatePhone(event) {
        const input = event.target;
        const phone = input.value.trim();
        const errorElement = input.closest('.form-group').querySelector('.phone-error');
        const pattern = /^1[3-9]\d{9}$/;

        if (errorElement) {
            errorElement.style.display = pattern.test(phone) ? 'none' : 'block';
        }
        input.classList.toggle('is-invalid', !pattern.test(phone));
        return pattern.test(phone);
    }

    // 车牌号验证
    function validateLicensePlate(input) {
        const plate = input.value.trim();
        if (plate === '') return true; // 选填字段
        const pattern = /^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领][A-Z][A-Z0-9]{5}$/;
        return pattern.test(plate);
    }

    // 初始化验证事件
    document.querySelector('input[name="idCard"]').addEventListener('blur', validateIdCard);
    document.querySelector('input[name="phone"]').addEventListener('blur', validatePhone);

    const appointmentDateInput = document.querySelector('input[name="appointmentDate"]');
    if (appointmentDateInput) {
        appointmentDateInput.addEventListener('change', function() {
            if (!validateDate(this)) {
                alert('预约日期必须为今天或未来');
                this.classList.add('is-invalid');
            } else {
                this.classList.remove('is-invalid');
            }
        });
        appointmentDateInput.min = new Date().toISOString().split('T')[0];
    }

    const vehicleInfoInput = document.querySelector('input[name="vehicleInfo"]');
    if (vehicleInfoInput) {
        vehicleInfoInput.addEventListener('blur', function() {
            if (!validateLicensePlate(this)) {
                const errorElement = this.closest('.form-group').querySelector('.plate-error');
                if (errorElement) {
                    errorElement.style.display = 'block';
                }
                this.classList.add('is-invalid');
            } else {
                const errorElement = this.closest('.form-group').querySelector('.plate-error');
                if (errorElement) {
                    errorElement.style.display = 'none';
                }
                this.classList.remove('is-invalid');
            }
        });
    }

    // 日期验证
    function validateDate(input) {
        const dateValue = input.value;
        if (!dateValue) return false;
        const today = new Date();
        const selectedDate = new Date(dateValue);
        return selectedDate >= today;
    }

    // 表单提交验证
    appointmentForm.addEventListener('submit', function(e) {
        const errorMessages = [];
        const requiredFields = [
            'applicantName', 'idCard', 'phone', 'appointmentDate', 'entryTime', 'unit'
        ];

        // 验证必填字段
        requiredFields.forEach(field => {
            const input = document.querySelector(`input[name="${field}"]`);
            if (input && !input.value.trim()) {
                errorMessages.push(`${input.placeholder || field} 不能为空`);
            }
        });

        // 验证申请人身份证和手机号
        if (!validateIdCard(document.querySelector('input[name="idCard"]'))) {
            errorMessages.push('申请人身份证号码无效');
        }

        if (!validatePhone(document.querySelector('input[name="phone"]'))) {
            errorMessages.push('申请人手机号码无效');
        }

        // 验证车牌号（如果有填写）
        const vehicleInput = document.querySelector('input[name="vehicleInfo"]');
        if (vehicleInput && vehicleInput.value.trim() && !validateLicensePlate(vehicleInput)) {
            errorMessages.push('车牌号格式不正确');
        }

        // 验证随行人员
        const companionForms = document.querySelectorAll('.companion-form');
        companionForms.forEach((form, index) => {
            const nameInput = form.querySelector('[name$="[name]"]');
            const idCardInput = form.querySelector('[name$="[idCard]"]');
            const phoneInput = form.querySelector('[name$="[phone]"]');

            if (!nameInput.value.trim()) {
                errorMessages.push(`随行人员${index+1}姓名不能为空`);
            }

            if (!idCardInput.value.trim()) {
                errorMessages.push(`随行人员${index+1}身份证不能为空`);
            } else if (!validateIdCard({ target: idCardInput })) {
                errorMessages.push(`随行人员${index+1}身份证格式不正确`);
            }

            if (!phoneInput.value.trim()) {
                errorMessages.push(`随行人员${index+1}手机号不能为空`);
            } else if (!validatePhone({ target: phoneInput })) {
                errorMessages.push(`随行人员${index+1}手机号格式不正确`);
            }
        });

        if (errorMessages.length > 0) {
            e.preventDefault();
            alert('请修正以下问题：\n' + errorMessages.join('\n'));
            document.querySelector('.is-invalid')?.scrollIntoView();
            return false;
        }

        // 确认提交信息
        const confirmMsg = `确认提交预约：\n` +
            `校区：${document.querySelector('input[name="campus"]:checked').value}\n` +
            `日期：${appointmentDateInput.value}\n` +
            `进校时间：${document.querySelector('input[name="entryTime"]').value}\n` +
            `总人数：${visitorCountInput.value}人`;

        if (!confirm(confirmMsg)) {
            e.preventDefault();
            return false;
        }

        return true;
    });
});