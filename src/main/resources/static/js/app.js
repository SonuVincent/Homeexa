// Prevent selecting a date before today, using the browser's local timezone.
document.addEventListener('DOMContentLoaded', () => {
    const dateInput = document.querySelector('input[type="date"]');
    if (dateInput) {
        const now = new Date();
        const localDate = new Date(now.getTime() - now.getTimezoneOffset() * 60000);
        dateInput.min = localDate.toISOString().split('T')[0];
    }
});
