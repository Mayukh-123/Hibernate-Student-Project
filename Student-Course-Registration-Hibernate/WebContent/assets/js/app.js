$(function () {

    // Client-side validation
    $(".validate-form").on("submit", function (event) {
        let valid = true;
        const form = this;

        $(form).find("[required]").each(function () {
            const value = String($(this).val() || "").trim();

            if (!value) {
                this.setAttribute("aria-invalid", "true");
                valid = false;
            } else {
                this.removeAttribute("aria-invalid");
            }
        });

        const email = $(form).find('input[type="email"]');

        if (email.length && email.val()) {
            const pattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!pattern.test(email.val().trim())) {
                email.attr("aria-invalid", "true");
                valid = false;
            }
        }

        if ($(form).data("password-check")) {
            const password = $(form).find('[name="password"]').val();
            const confirm = $(form).find('[name="confirmPassword"]').val();

            if (password !== confirm) {
                $(form).find('[name="confirmPassword"]')
                    .attr("aria-invalid", "true");
                alert("Passwords do not match.");
                valid = false;
            }

            if (password && password.length < 8) {
                alert("Password must contain at least 8 characters.");
                valid = false;
            }
        }

        if (!valid) {
            event.preventDefault();
            $(form).find('[aria-invalid="true"]').first().trigger("focus");
        }
    });

    $("input, select").on("input change", function () {
        $(this).removeAttr("aria-invalid");
    });

    // Live seat meter powered by the server-side availability endpoint
    $(".seat-meter[data-course-id]").each(function () {
        const meter = $(this);
        const courseId = meter.data("course-id");
        const card = meter.closest(".course-card");
        const pill = card.find(".seat-pill");
        const status = card.find(".seat-status");
        const button = card.find(".register-button");
        const number = card.find(".seat-number");
        const fill = meter.find(".seat-meter-fill");

        $.ajax({
            url: window.APP_CONTEXT + "/api/course-seats",
            method: "GET",
            dataType: "json",
            cache: false,
            data: { courseId: courseId }

        }).done(function (data) {
            const available = Number(data.availableSeats);
            const total = Number(meter.data("total"));
            const percent = total > 0 ? Math.max(0, Math.min(100, available / total * 100)) : 0;

            fill.css("width", percent + "%");
            number.text(available + " / " + total);

            if (available <= 0) {
                pill.text("FULL").addClass("full");
                status.text("This course has no remaining seats.");
                button.prop("disabled", true);
            } else {
                pill.text(available + " seats left").removeClass("full");
                status.text(
                    percent <= 20
                        ? "Filling quickly — only " + available + " seat(s) remain."
                        : available + " seat(s) are currently available."
                );
                button.prop("disabled", false);
            }

        }).fail(function () {
            status.text("Live availability could not be refreshed. The server will verify seats during registration.");
        });
    });

    // Confirm course deletion
    $(".confirm-delete").on("submit", function (event) {
        if (!window.confirm("Are you sure you want to delete this course?")) {
            event.preventDefault();
        }
    });
});