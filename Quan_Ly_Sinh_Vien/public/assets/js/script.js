// --- GLOBAL STATE & UTILS ---
let currentUser = null; // null: not logged in. { role: 'student' | 'lecturer' | 'admin', name: '...' }

function showBanner(message, type = 'success') {
    const banner = document.getElementById('global-banner');
    banner.textContent = message;
    banner.className = `banner banner-${type}`; // Reset classes
    
    // Trigger animation
    banner.classList.add('show');
    
    // Hide after a delay
    setTimeout(() => {
        banner.classList.remove('show');
    }, 2500);
}

// --- MOCK DATA ---
const mockData = {
    majors: ["Khoa học Máy tính", "Kỹ thuật Điện", "Cơ khí Chế tạo máy", "Kinh tế Năng lượng", "Quản trị Kinh doanh"],
    courses: ["Giải tích I", "Vật lý I", "Lập trình C++", "Cấu trúc dữ liệu", "Kinh tế vi mô"],
    lecturers: ["Nguyễn Văn A", "Trần Thị B", "Lê Văn C"],
    schoolYears: ["K65", "K66", "K67", "K68"]
};

// --- ROUTING/PAGE MANAGEMENT ---
function navigateTo(pageId, params = null) {
    const mainContent = document.querySelector('.main-content');
    
    // Simple page transition
    mainContent.style.opacity = 0;
    
    setTimeout(() => {
        mainContent.innerHTML = ''; // Clear previous content
        let pageContent = '';
        
        // Simulate fetching page content
        if (pageId.startsWith('home')) {
            pageContent = getHomePageContent();
            mainContent.innerHTML = pageContent;
            if (params && params.section) {
                setTimeout(() => {
                    const element = document.getElementById(params.section);
                    if (element) {
                        element.scrollIntoView({ behavior: 'smooth' });
                    }
                }, 100);
            }
        } else if (pageId === 'login') {
            pageContent = getLoginPageContent();
        } else if (pageId === 'register') {
            pageContent = getRegisterPageContent();
        } else if (currentUser) { // Authenticated pages
            switch(pageId) {
                // Student Pages
                case 'sv-quanly-lophoc': pageContent = getStudentManageClassContent(); break;
                case 'sv-dangky-lophoc': pageContent = getStudentRegisterForClassContent(); break;
                case 'sv-quanly-diemso': pageContent = getStudentManageGradesContent(); break;
                case 'sv-quanly-taikhoan': pageContent = getManageAccountContent('student'); break;
                case 'sv-xem-giohang': pageContent = getStudentCartContent(); break;
                case 'sv-lichsu-thanhtoan': pageContent = getStudentPaymentHistoryContent(); break;
                // Lecturer Pages
                case 'gv-quanly-lophoc': pageContent = getLecturerManageClassContent(); break;
                case 'gv-dangky-dayhoc': pageContent = getLecturerRegisterToTeachContent(); break;
                case 'gv-quanly-diemso': pageContent = getLecturerManageGradesContent(); break;
                case 'gv-quanly-taikhoan': pageContent = getManageAccountContent('lecturer'); break;
                case 'gv-xem-luong': pageContent = getLecturerSalaryContent(); break;
                // Admin Pages
                case 'admin-quanly-sinhvien': pageContent = getAdminManageStudentsContent(); break;
                case 'admin-quanly-giangvien': pageContent = getAdminManageLecturersContent(); break;
                case 'admin-phancong-giangday': pageContent = getAdminAssignTeachingContent(); break;
                case 'admin-danhsach-lophoc': pageContent = getAdminClassListContent(); break;
                default: pageContent = getHomePageContent();
            }
        } else {
            // Not logged in, redirect to login
            pageContent = getLoginPageContent();
        }
        
        mainContent.innerHTML = pageContent;
        mainContent.style.opacity = 1;

    }, 200); // Wait for fade out transition
    
    updateNav();
    window.scrollTo(0, 0); // Scroll to top on page change
}

// --- NAVIGATION BAR LOGIC ---
function updateNav() {
    const nav = document.querySelector('.main-nav');
    let navHtml = '<ul>';
    navHtml += `<li><a href="#" onclick="event.preventDefault(); navigateTo('home')">Trang chủ</a></li>`;
    navHtml += `<li><a href="#" onclick="event.preventDefault(); navigateTo('home', {section: 'home-gioithieu'})">Giới thiệu</a></li>`;
    navHtml += `<li><a href="#" onclick="event.preventDefault(); navigateTo('home', {section: 'home-bantin'})">Bản tin</a></li>`;
    navHtml += `<li><a href="#" onclick="event.preventDefault(); navigateTo('home', {section: 'home-lienhe'})">Liên lạc</a></li>`;
    
    if (currentUser) {
        // Logged in user
        if (currentUser.role === 'student') {
            navHtml += getDropdownNav('Tác vụ tài chính', [
                { label: 'Xem giỏ hàng', link: "navigateTo('sv-xem-giohang')" },
                { label: 'Lịch sử thanh toán', link: "navigateTo('sv-lichsu-thanhtoan')" },
            ]);
            navHtml += getDropdownNav('Chức năng', [
                { label: 'Quản lý lớp học', link: '#', sub: [
                    { label: 'Các lớp đang học', link: "navigateTo('sv-quanly-lophoc')"},
                ]},
                { label: 'Đăng ký lớp học', link: "navigateTo('sv-dangky-lophoc')" },
                { label: 'Quản lý điểm số', link: "navigateTo('sv-quanly-diemso')"},
                { label: 'Quản lý tài khoản', link: "navigateTo('sv-quanly-taikhoan')" },
            ]);
        } else if (currentUser.role === 'lecturer') {
            navHtml += getDropdownNav('Tác vụ tài chính', [
                { label: 'Xem lương thưởng', link: "navigateTo('gv-xem-luong')" },
            ]);
            navHtml += getDropdownNav('Chức năng', [
                { label: 'Quản lý lớp học', link: "navigateTo('gv-quanly-lophoc')"},
                { label: 'Đăng ký dạy học', link: "navigateTo('gv-dangky-dayhoc')" },
                { label: 'Quản lý điểm số', link: "navigateTo('gv-quanly-diemso')" },
                { label: 'Quản lý tài khoản', link: "navigateTo('gv-quanly-taikhoan')" },
            ]);
        } else if (currentUser.role === 'admin') {
             navHtml += getDropdownNav('Chức năng', [
                { label: 'Quản lý sinh viên', link: "navigateTo('admin-quanly-sinhvien')" },
                { label: 'Quản lý giảng viên', link: "navigateTo('admin-quanly-giangvien')" },
                { label: 'Quản lý lớp học', link: '#', sub: [
                    { label: 'Phân công giảng dạy', link: "navigateTo('admin-phancong-giangday')" },
                    { label: 'Danh sách lớp học', link: "navigateTo('admin-danhsach-lophoc')" }
                ]},
                { label: 'Thống kê', link: '#' }, // Placeholder
             ]);
        }
        navHtml += `<li><a href="#" class="nav-button" onclick="event.preventDefault(); toggleLogoutConfirm(true)">${currentUser.name} (Đăng xuất)</a></li>`;
    } else {
        // Not logged in
        navHtml += `<li><a href="#" onclick="event.preventDefault(); navigateTo('login')">Đăng nhập</a></li>`;
    }
    navHtml += '</ul>';
    nav.innerHTML = navHtml;
}

function getDropdownNav(title, items) {
    let html = `<li class="dropdown">
        <a href="javascript:void(0);" class="nav-button">${title} &#9662;</a>
        <div class="dropdown-menu">`;
    items.forEach(item => {
        if (item.sub) {
            html += `<div class="sub-dropdown">
                        <a href="javascript:void(0);">${item.label} &#9656;</a>
                        <div class="sub-dropdown-menu">`;
            item.sub.forEach(subItem => {
                 html += `<a href="#" onclick="${subItem.link}; event.preventDefault();">${subItem.label}</a>`;
            });
            html += `</div></div>`;
        } else {
            html += `<a href="#" onclick="${item.link}; event.preventDefault();">${item.label}</a>`;
        }
    });
    html += `</div></li>`;
    return html;
}

// --- AUTHENTICATION LOGIC ---
function login(event) {
    event.preventDefault();
    const username = document.getElementById('username').value;
    // Simple logic: if username contains 'sv', student; 'gv', lecturer; 'ad', admin
    if (username.toLowerCase().includes('sv')) {
        currentUser = { role: 'student', name: 'Sinh Viên A' };
    } else if (username.toLowerCase().includes('gv')) {
        currentUser = { role: 'lecturer', name: 'Giảng Viên B' };
    } else if (username.toLowerCase().includes('ad')) {
        currentUser = { role: 'admin', name: 'Admin C' };
    } else {
        showBanner('Tài khoản không hợp lệ! Gợi ý: sv, gv, ad', 'danger');
        return;
    }
    navigateTo('home');
}

function register(event) {
    event.preventDefault();
    showBanner('Yêu cầu đăng ký đã được gửi tới Admin để phê duyệt!', 'success');
    setTimeout(() => navigateTo('login'), 2600);
}

function toggleLogoutConfirm(show) {
    const confirmBox = document.getElementById('logout-confirm');
    confirmBox.style.display = show ? 'block' : 'none';
}

function logout() {
    currentUser = null;
    toggleLogoutConfirm(false);
    navigateTo('home');
}

function toggleRegisterForm() {
    const role = document.getElementById('roleSelect').value;
    document.getElementById('student-fields').style.display = role === 'student' ? 'block' : 'none';
    document.getElementById('lecturer-fields').style.display = role === 'lecturer' ? 'block' : 'none';
}


// --- HTML CONTENT GENERATORS ---

function getHomePageContent() {
    return `<section id="home-main" class="home-section" style="padding-top: 120px;">
                <h1>Chào mừng đến với Hệ thống Quản lý Sinh viên</h1>
                <p>Nơi quản lý thông tin học tập, giảng dạy một cách hiệu quả và minh bạch.</p>
            </section>
            <section id="home-gioithieu" class="home-section">
                <h2>Giới thiệu về trường</h2>
                <p>Lịch sử hình thành và phát triển của trường Đại học Bách Khoa Hà Nội...</p>
            </section>
            <section id="home-bantin" class="home-section">
                <h2>Bản tin trường</h2>
                <p>Các tin tức, sự kiện nổi bật trong tuần...</p>
            </section>
            <section id="home-lienhe" class="home-section">
                <h2>Thông tin liên lạc</h2>
                <p>Địa chỉ: Số 1 Đại Cồ Việt, Hai Bà Trưng, Hà Nội. Email: contact@hust.edu.vn</p>
            </section>`;
}
function getLoginPageContent() {
    return `<div class="auth-form">
                <h2>Đăng nhập</h2>
                <form onsubmit="login(event)">
                    <div class="form-group">
                        <label for="username">Username / Email / Số điện thoại</label>
                        <input type="text" id="username" required>
                    </div>
                    <div class="form-group">
                        <label for="password">Mật khẩu</label>
                        <input type="password" id="password" required>
                    </div>
                    <button type="submit" class="btn btn-primary" style="width: 100%;">Đăng nhập</button>
                    <div style="text-align: center; margin-top: 1rem;">
                        <a href="#" onclick="event.preventDefault(); navigateTo('register')">Đăng ký tài khoản mới</a> |
                        <a href="#">Quên mật khẩu?</a>
                    </div>
                </form>
            </div>`;
}
function getRegisterPageContent() {
    return `<div class="auth-form" style="max-width: 600px;">
                <h2>Đăng ký tài khoản</h2>
                <form onsubmit="register(event)">
                    <div class="form-group">
                        <label for="roleSelect">Bạn là?</label>
                        <select id="roleSelect" onchange="toggleRegisterForm()" required>
                            <option value="">-- Chọn vai trò --</option>
                            <option value="student">Sinh viên</option>
                            <option value="lecturer">Giảng viên</option>
                        </select>
                    </div>
                    <div id="student-fields" style="display: none;">
                        <div class="form-group">
                            <label>Niên khóa</label>
                            <select required>${mockData.schoolYears.map(y => `<option>${y}</option>`).join('')}</select>
                        </div>
                    </div>
                    <div id="lecturer-fields" style="display: none;">
                        <div class="form-group"><label>Chức vụ</label><select required><option>Giảng viên</option><option>Trưởng khoa</option></select></div>
                         <div class="form-group"><label>Chuyên ngành</label><select required>${mockData.majors.map(m => `<option>${m}</option>`).join('')}</select></div>
                    </div>
                    <div class="form-group"><label>Họ và tên</label><input type="text" required></div>
                    <div class="form-group"><label>Ngày sinh</label><input type="date" required></div>
                    <div class="form-group"><label>Giới tính</label><select required><option>Nam</option><option>Nữ</option></select></div>
                    <div class="form-group"><label>Quê quán</label><input type="text" required></div>
                    <div class="form-group"><label>Email</label><input type="email" required></div>
                    <div class="form-group"><label>Số điện thoại</label><input type="tel" required></div>
                    <button type="submit" class="btn btn-primary" style="width: 100%;">Đăng ký</button>
                </form>
            </div>`;
}
function getStudentManageClassContent() {
    return `<div class="container">
                <div class="page-header"><h2>Quản lý Lớp học</h2></div>
                <h3>Các lớp đang học</h3>
                <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Giảng viên</th><th>Lịch học</th><th>Trạng thái</th><th>Chi tiết</th></tr></thead><tbody><tr><td>IT1110</td><td>Giải tích I</td><td>Giải tích I</td><td>Nguyễn Văn A</td><td>Thứ 2 (7:00-9:00)</td><td><span class="status status-green">Đang học</span></td><td><a href="#">Xem</a></td></tr><tr><td>IT3040</td><td>Cấu trúc dữ liệu</td><td>Cấu trúc dữ liệu</td><td>Trần Thị B</td><td>Thứ 4 (13:00-15:00)</td><td><span class="status status-green">Đang học</span></td><td><a href="#">Xem</a></td></tr></tbody></table>
                <h3 style="margin-top: 2rem;">Lịch sử tham gia học</h3>
                <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Giảng viên</th><th>Trạng thái</th><th>Chi tiết</th></tr></thead><tbody><tr><td>PH1110</td><td>Vật lý I</td><td>Vật lý I</td><td>Lê Văn C</td><td><span class="status status-green">Hoàn thành</span></td><td><a href="#">Xem</a></td></tr><tr><td>ED1234</td><td>Kỹ năng mềm</td><td>Kỹ năng mềm</td><td>Phạm Thị D</td><td><span class="status status-red">Dừng học</span></td><td><a href="#">Xem</a></td></tr></tbody></table>
            </div>`;
}
function getStudentRegisterForClassContent() {
    return `<div class="container">
                <div class="page-header"><h2>Đăng ký Lớp học</h2></div>
                <div class="filter-bar">
                    <div class="filter-group"><label>Tìm theo Tên/Mã lớp</label><input type="text" placeholder="Nhập từ khóa..."></div>
                    <div class="filter-group"><label>Môn học</label><select><option>Tất cả</option>${mockData.courses.map(c => `<option>${c}</option>`).join('')}</select></div>
                    <div class="filter-group"><label>Ngày học</label><select><option>Tất cả</option><option>Thứ 2</option><option>Thứ 3</option><option>Thứ 4</option><option>Thứ 5</option><option>Thứ 6</option></select></div>
                    <div class="filter-group"><label>Thời gian</label><select><option>Tất cả</option><option>Sáng (Từ 7h)</option><option>Chiều (Từ 13h)</option><option>Tối (Từ 19h)</option></select></div>
                    <button class="btn btn-primary">Tìm kiếm</button>
                    <div class="toggle-switch"><label for="conflict-toggle">Chỉ hiện lớp không trùng lịch</label><input type="checkbox" id="conflict-toggle"></div>
                </div>
                <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Giảng viên</th><th>Lịch học</th><th>Sĩ số</th><th></th></tr></thead><tbody><tr><td>MI1141</td><td><a href="#">Giải tích II</a></td><td>Giải tích II</td><td>Nguyễn Văn A</td><td>Thứ 3 (9:00-11:00)</td><td>55/100</td><td><button class="btn btn-success" onclick="showBanner('Đã thêm vào giỏ hàng', 'success')">Thêm vào giỏ</button></td></tr><tr><td>IT3940</td><td><a href="#">Project I</a></td><td>Project I</td><td>Trần Thị B</td><td>Thứ 5 (13:00-16:00)</td><td>10/20</td><td><button class="btn btn-success" onclick="showBanner('Đã thêm vào giỏ hàng', 'success')">Thêm vào giỏ</button></td></tr></tbody></table>
            </div>`;
}
function getStudentManageGradesContent() {
    return `<div class="container">
        <div class="page-header"><h2>Quản lý Điểm số</h2></div>
        <h3>Xem điểm các khóa đã học</h3>
        <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Giảng viên</th><th>Ngày hoàn thành</th><th>Điểm</th><th>Hệ số</th><th>Nhận xét</th><th></th></tr></thead><tbody><tr><td>PH1110</td><td>Vật lý I</td><td>Lê Văn C</td><td>15/12/2024</td><td>8.5</td><td>10</td><td>Có cố gắng</td><td><button class="btn btn-outline">Bản tổng kết</button></td></tr><tr><td>EM2220</td><td>Kinh tế vĩ mô</td><td>Hoàng Thị E</td><td>18/12/2024</td><td>A</td><td>4</td><td>Tốt</td><td><button class="btn btn-outline">Bản tổng kết</button></td></tr></tbody></table>
        <h3 style="margin-top: 2rem;">Tính toán điểm số</h3>
        <div><button class="btn btn-primary" id="calc-gpa-btn">Tính điểm GPA trung bình</button><p>Điểm GPA hiện tại: <span id="gpa-result"></span></p></div>
        <div><button class="btn btn-primary" id="calc-credit-btn">Tính số tín chỉ đã hoàn thành</button><p>Số tín chỉ đã hoàn thành: <span id="credit-result"></span></p></div>
    </div>`;
}
function getManageAccountContent(role) {
    const isStudent = role === 'student';
    return `
    <div class="container">
        <div class="page-header"><h2>Quản lý tài khoản</h2></div>
        <form>
            <div class="form-group"><label>${isStudent ? 'Mã sinh viên' : 'Mã giảng viên'}</label><input type="text" value="${isStudent ? '20201234' : 'GV001'}" readonly></div>
            <div class="form-group"><label>Họ tên</label><input type="text" value="${isStudent ? 'Sinh Viên A' : 'Giảng Viên B'}" readonly></div>
            <div class="form-group"><label>Username</label><input type="text" value="${isStudent ? 'sv.a' : 'gv.b'}"></div>
            <div class="form-group"><label>Password</label><input type="password" value="********"></div>
            <div class="form-group"><label>Ngày sinh</label><input type="date" value="2002-01-01"></div>
            <div class="form-group"><label>Giới tính</label><select><option selected>Nam</option><option>Nữ</option></select></div>
            <div class="form-group"><label>Quê quán</label><input type="text" value="Hà Nội"></div>
            <div class="form-group"><label>Email</label><input type="email" value="${isStudent ? 'a.sv20201234' : 'b.gv' }@hust.edu.vn"></div>
            <div class="form-group"><label>Số điện thoại</label><input type="tel" value="0987654321"></div>
            ${isStudent ? `
                <div class="form-group"><label>Ngày nhập học</label><input type="text" value="05/09/2020" readonly></div>
                <div class="form-group"><label>Học bổng</label><input type="text" value="Không" readonly></div>
                <div class="form-group"><label>Trạng thái</label><input type="text" value="Đang học" readonly></div>
            ` : `
                <div class="form-group"><label>Chức vụ</label><input type="text" value="Giảng viên" readonly></div>
                <div class="form-group"><label>Chuyên ngành</label><input type="text" value="Khoa học Máy tính" readonly></div>
                <div class="form-group"><label>Lương tháng</label><input type="text" value="15,000,000 VND" readonly></div>
            `}
            <button type="button" class="btn btn-primary" onclick="showBanner('Cập nhật thông tin thành công')">Lưu thay đổi</button>
        </form>
    </div>`;
}
function getStudentCartContent() {
    return `<div class="container">
        <div class="page-header"><h2>Giỏ hàng</h2></div>
        <div class="cart-item"><input type="checkbox" id="class1" checked><label for="class1"><h4>Giải tích II (MI1141)</h4><p>Giảng viên: Nguyễn Văn A | Lịch học: Thứ 3 (9:00-11:00) | Học phí: 1,500,000 VND</p></label></div>
        <div class="cart-item"><input type="checkbox" id="class2" checked><label for="class2"><h4>Project I (IT3940)</h4><p>Giảng viên: Trần Thị B | Lịch học: Thứ 5 (13:00-16:00) | Học phí: 2,000,000 VND</p></label></div>
        <div class="cart-summary"><h3>Tổng kết thanh toán</h3><p>Số lớp đã chọn: <strong>2</strong></p><p>Tổng tiền ban đầu: <strong>3,500,000 VND</strong></p><p>Khấu trừ học bổng: <strong>0%</strong></p><hr><p><strong>Tổng tiền cần thanh toán: 3,500,000 VND</strong></p><button class="btn btn-success" style="float: right;" onclick="showBanner('Thanh toán thành công!')">Thanh toán</button><div style="clear: both;"></div></div>
    </div>`;
}
function getStudentPaymentHistoryContent() {
     return `<div class="container">
        <div class="page-header"><h2>Lịch sử thanh toán</h2></div>
        <div class="payment-history-item">
            <h4>Ngày thanh toán: 15/08/2024</h4>
            <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Học phí</th></tr></thead><tbody><tr><td>IT1110</td><td>Giải tích I</td><td>1,500,000 VND</td></tr><tr><td>IT3040</td><td>Cấu trúc dữ liệu</td><td>2,000,000 VND</td></tr></tbody></table>
            <div style="text-align: right; margin-top: 1rem;"><p><strong>Số lớp đã thanh toán: 2</strong></p><p><strong>Tổng tiền: 3,500,000 VND</strong></p><a href="#">Xem biên lai</a></div>
        </div>
    </div>`;
}
function getLecturerManageClassContent() {
    return `<div class="container">
        <div class="page-header"><h2>Quản lý lớp học</h2></div>
        <h3>Các lớp đang dạy</h3>
        <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Lịch dạy</th><th>Sĩ số</th><th>Trạng thái</th></tr></thead><tbody><tr><td>IT3040</td><td><a href="#">Cấu trúc dữ liệu</a></td><td>Cấu trúc dữ liệu</td><td>Thứ 4 (13:00-15:00)</td><td>45/60</td><td><span class="status status-green">Đang dạy</span></td></tr></tbody></table>
        <h3 style="margin-top: 2rem;">Điểm danh sinh viên</h3><p>Chọn lớp để điểm danh:</p><ul><li><a href="#">Lớp IT3040 - Cấu trúc dữ liệu</a></li></ul>
    </div>`;
}
function getLecturerRegisterToTeachContent() {
    return `<div class="container">
        <div class="page-header"><h2>Đăng ký dạy học</h2></div>
        <p>Đây là danh sách các lớp học hiện chưa có giảng viên phụ trách. Bạn có thể gửi yêu cầu để được phân công giảng dạy.</p>
        <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Lịch học</th><th>Sĩ số dự kiến</th><th></th></tr></thead><tbody><tr><td>ET4490</td><td>Xử lý tín hiệu số</td><td>Xử lý tín hiệu số</td><td>Thứ 6 (9:00-11:00)</td><td>80</td><td><button class="btn btn-primary" onclick="showBanner('Yêu cầu đã được gửi đi', 'success')">Gửi yêu cầu</button></td></tr><tr><td>MI1120</td><td>Xác suất thống kê</td><td>Xác suất thống kê</td><td>Thứ 2 (15:00-17:00)</td><td>120</td><td><button class="btn btn-primary" onclick="showBanner('Yêu cầu đã được gửi đi', 'success')">Gửi yêu cầu</button></td></tr></tbody></table>
    </div>`;
}
function getLecturerManageGradesContent() {
    return `<div class="container">
        <div class="page-header"><h2>Quản lý điểm số - Nhập điểm</h2></div>
        <p>Chọn lớp để nhập điểm:</p><ul><li><a href="#">Lớp PH1110 - Vật lý I (Đã hoàn thành)</a></li></ul><hr>
        <h4>Nhập điểm cho lớp PH1110</h4>
        <div class="filter-bar"><div class="filter-group"><label>Hệ số điểm</label><select><option>Hệ 10</option><option>Hệ 4</option></select></div><div class="filter-group"><label>Ngày hoàn thành</label><input type="date" value="2024-12-15"></div></div>
        <table><thead><tr><th>Mã SV</th><th>Họ tên</th><th>Điểm tổng kết</th><th>Ghi chú</th><th></th></tr></thead><tbody><tr><td>20201111</td><td>Nguyễn Văn X</td><td><input type="number" step="0.1" placeholder="Nhập điểm"></td><td><input type="text" placeholder="Nhập ghi chú"></td><td></td></tr><tr><td>20202222</td><td>Trần Thị Y</td><td>8.5</td><td>Có cố gắng</td><td><a href="#" style="color: blue; text-decoration: underline;">Sửa đổi</a></td></tr></tbody></table>
        <div style="text-align: right; margin-top: 1.5rem;"><button class="btn btn-warning" onclick="showBanner('Đã cập nhật điểm học sinh', 'success')">Hoàn thành</button></div>
    </div>`;
}
function getLecturerSalaryContent() {
    return `<div class="container">
        <div class="page-header"><h2>Lương và Thưởng</h2></div>
        <h3>Lịch sử nhận lương</h3>
        <table><thead><tr><th>Kỳ</th><th>Lương cơ bản</th><th>Thưởng</th><th>Tổng nhận</th><th>Ngày nhận</th></tr></thead><tbody><tr><td>Tháng 08/2025</td><td>15,000,000</td><td>2,000,000</td><td>17,000,000</td><td>05/09/2025</td></tr><tr><td>Tháng 07/2025</td><td>15,000,000</td><td>0</td><td>15,000,000</td><td>05/08/2025</td></tr></tbody></table>
    </div>`;
}
function getAdminManageStudentsContent() {
    return `<div class="container">
        <div class="page-header"><h2>Quản lý sinh viên</h2></div>
        <div class="filter-bar"><button class="btn btn-danger">Xóa sinh viên</button><button class="btn btn-primary">Reset mật khẩu</button></div>
        <table><thead><tr><th><input type="checkbox"></th><th>Mã SV</th><th>Niên khóa</th><th>Họ tên</th><th>Ngày sinh</th><th>Giới tính</th><th>Ngày nhập học</th><th>Trạng thái</th></tr></thead><tbody><tr><td><input type="checkbox"></td><td>20201234</td><td>K65</td><td>Sinh Viên A</td><td>01/01/2002</td><td>Nam</td><td>05/09/2020</td><td><span class="status status-green">Đang học</span></td></tr><tr><td><input type="checkbox"></td><td>20195678</td><td>K64</td><td>Sinh Viên B</td><td>02/02/2001</td><td>Nữ</td><td>05/09/2019</td><td><span class="status status-grey">Tốt nghiệp</span></td></tr></tbody></table>
    </div>`;
}
function getAdminManageLecturersContent() {
    return `<div class="container">
        <div class="page-header"><h2>Quản lý giảng viên</h2></div>
        <div class="filter-bar"><button class="btn btn-danger">Xóa giảng viên</button><button class="btn btn-primary">Reset mật khẩu</button></div>
        <table><thead><tr><th><input type="checkbox"></th><th>Mã GV</th><th>Khoa</th><th>Họ tên</th><th>Chức vụ</th><th>Chuyên ngành</th><th>Lương</th></tr></thead><tbody><tr><td><input type="checkbox"></td><td>GV001</td><td>CNTT</td><td>Giảng Viên B</td><td>Giảng viên</td><td>Khoa học Máy tính</td><td>15,000,000</td></tr></tbody></table>
    </div>`;
}
function getAdminAssignTeachingContent() {
    return `<div class="container">
        <div class="page-header"><h2>Phân công giảng dạy</h2></div>
        <h3>Phân công GV phụ trách</h3>
        <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Giảng viên</th></tr></thead><tbody><tr><td>ET4490</td><td>Xử lý tín hiệu số</td><td>Xử lý tín hiệu số</td><td><select><option>-- Chọn GV --</option>${mockData.lecturers.map(l => `<option>${l}</option>`).join('')}</select></td></tr><tr><td>IT3040</td><td>Cấu trúc dữ liệu</td><td>Cấu trúc dữ liệu</td><td><span>Trần Thị B</span><br><a href="#" style="font-size: 0.9em;">Đổi giảng viên</a></td></tr></tbody></table>
        <div style="text-align: right; margin-top: 1.5rem;"><button class="btn btn-grey">Hủy các thay đổi</button><button class="btn btn-danger" onclick="showBanner('Đã lưu các thay đổi thành công')">Lưu các thay đổi</button></div>
    </div>`;
}
function getAdminClassListContent() {
    return `
    <div class="container">
        <div class="page-header" style="display: flex; justify-content: space-between; align-items: center;">
            <h2>Danh sách lớp học</h2>
            <button class="btn btn-success" onclick="openCreateClassModal()">+ Tạo mới lớp học</button>
        </div>
         <table><thead><tr><th>Mã lớp</th><th>Tên lớp</th><th>Môn học</th><th>Giảng viên</th><th>Sĩ số</th></tr></thead><tbody><tr><td>IT1110</td><td>Giải tích I</td><td>Giải tích I</td><td>Nguyễn Văn A</td><td>110</td></tr></tbody></table>
    </div>`;
}
function openCreateClassModal() {
    const modal = document.getElementById('admin-modal');
    const content = document.getElementById('admin-modal-content');
    content.innerHTML = `<h3>Tạo lớp học mới (theo môn học)</h3>
        <form onsubmit="event.preventDefault(); createClass();">
            <div class="form-group"><label>Tên lớp</label><input type="text" required></div>
            <div class="form-group"><label>Môn học</label><select required>${mockData.courses.map(c => `<option>${c}</option>`).join('')}</select></div>
            <div class="form-group"><label>Giảng viên</label><select><option value="">-- Bỏ trống --</option>${mockData.lecturers.map(l => `<option>${l}</option>`).join('')}</select></div>
            <div class="form-group"><label>Ngày học</label><select><option>Thứ 2</option><option>Thứ 3</option><option>Thứ 4</option><option>Thứ 5</option><option>Thứ 6</option></select></div>
            <div class="form-group"><label>Giờ bắt đầu</label><input type="time"></div>
            <div class="form-group"><label>Học phí</label><input type="number"></div>
            <div class="form-group"><label>Sĩ số tối đa</label><input type="number"></div>
            <div style="text-align: right;">
                <button type="button" class="btn btn-grey" onclick="closeAdminModal()">Hủy tạo lớp</button>
                <button type="submit" class="btn btn-primary">Tạo lớp học</button>
            </div>
        </form>`;
    modal.style.display = 'flex';
}
function closeAdminModal() {
    document.getElementById('admin-modal').style.display = 'none';
}
function createClass() {
    closeAdminModal();
    showBanner('Tạo lớp thành công!', 'success');
}

// --- INITIALIZATION ---
document.addEventListener('DOMContentLoaded', function() {
    // Start at login page
    navigateTo('login');
});