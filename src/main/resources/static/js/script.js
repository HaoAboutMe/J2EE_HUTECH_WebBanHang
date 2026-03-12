// Banner Slider
let slideIndex = 0;

document.addEventListener('DOMContentLoaded', function() {
    const slides = document.querySelectorAll(".slide");

    if (slides.length > 0) {
        // Hàm hiển thị slide
        function showSlide(index) {
            // Reset index nếu vượt quá số lượng slide
            if (index >= slides.length) slideIndex = 0;
            if (index < 0) slideIndex = slides.length - 1;

            // Ẩn tất cả slide
            slides.forEach(slide => slide.classList.remove("active"));

            // Hiện slide hiện tại
            slides[slideIndex].classList.add("active");
        }

        // Hàm chuyển slide khi click nút
        window.moveSlide = function(n) {
            slideIndex += n;
            showSlide(slideIndex);
        }

        // Tự động chuyển slide sau 3 giây
        setInterval(() => {
            slideIndex++;
            showSlide(slideIndex);
        }, 3000);

        // Hiển thị slide đầu tiên
        showSlide(slideIndex);
    }
});

// Format số thành định dạng tiền tệ VN
function formatCurrency(number) {
    return new Intl.NumberFormat('vi-VN', {
        style: 'currency',
        currency: 'VND'
    }).format(number);
}

// Smooth scroll
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        e.preventDefault();
        const target = document.querySelector(this.getAttribute('href'));
        if (target) {
            target.scrollIntoView({
                behavior: 'smooth'
            });
        }
    });
});

