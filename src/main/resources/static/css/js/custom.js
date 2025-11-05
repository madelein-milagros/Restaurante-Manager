// Custom JavaScript for Sabor Gourmet - Mejoras de UX/UI
document.addEventListener('DOMContentLoaded', function() {

    // Inicializar tooltips de Bootstrap
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    const tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });

    // Confirmaciones antes de acciones destructivas
    const deleteButtons = document.querySelectorAll('a[href*="eliminar"], a[href*="delete"], a[href*="desactivar"]');
    deleteButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            const message = this.getAttribute('data-confirm') ||
                '¿Está seguro de realizar esta acción?';
            if (!confirm(message)) {
                e.preventDefault();
            }
        });
    });

    // Auto-ocultar alertas después de 5 segundos
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            if (alert.classList.contains('alert-danger') ||
                alert.classList.contains('alert-success') ||
                alert.classList.contains('alert-warning')) {
                const bsAlert = new bootstrap.Alert(alert);
                bsAlert.close();
            }
        }, 5000);
    });

    // Mejorar experiencia de formularios
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            const submitBtn = this.querySelector('button[type="submit"]');
            if (submitBtn) {
                submitBtn.disabled = true;
                submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Procesando...';

                // Re-habilitar después de 10 segundos por si hay error
                setTimeout(() => {
                    submitBtn.disabled = false;
                    submitBtn.innerHTML = submitBtn.getAttribute('data-original-text') || 'Guardar';
                }, 10000);
            }
        });
    });

    // Guardar texto original de botones
    document.querySelectorAll('button[type="submit"]').forEach(btn => {
        btn.setAttribute('data-original-text', btn.innerHTML);
    });

    // Efectos de hover para tarjetas
    const cards = document.querySelectorAll('.card, .dashboard-card');
    cards.forEach(card => {
        card.style.transition = 'all 0.3s ease';
    });

    // Mejorar selects
    const selects = document.querySelectorAll('select');
    selects.forEach(select => {
        select.classList.add('form-select', 'form-control-custom');
    });

    // Animación de entrada para elementos
    const animatedElements = document.querySelectorAll('.card, .btn, .alert');
    animatedElements.forEach((element, index) => {
        element.style.opacity = '0';
        element.style.transform = 'translateY(20px)';

        setTimeout(() => {
            element.style.transition = 'all 0.6s ease';
            element.style.opacity = '1';
            element.style.transform = 'translateY(0)';
        }, index * 100);
    });

    // Función para calcular totales en tiempo real en formularios de pedidos
    const quantityInputs = document.querySelectorAll('input[name*="cantidad"]');
    quantityInputs.forEach(input => {
        input.addEventListener('input', function() {
            updateRowTotal(this);
            updateGrandTotal();
        });
    });

    // Funcionalidad de búsqueda en tiempo real para tablas
    const searchInputs = document.querySelectorAll('input[type="search"]');
    searchInputs.forEach(input => {
        input.addEventListener('input', function() {
            const searchTerm = this.value.toLowerCase();
            const table = this.closest('.card').querySelector('table');
            if (table) {
                const rows = table.querySelectorAll('tbody tr');
                rows.forEach(row => {
                    const text = row.textContent.toLowerCase();
                    row.style.display = text.includes(searchTerm) ? '' : 'none';
                });
            }
        });
    });
});

// Función para actualizar subtotal por fila
function updateRowTotal(input) {
    const row = input.closest('.row, tr');
    const price = parseFloat(row.querySelector('input[readonly]')?.value ||
        row.querySelector('.price')?.textContent.replace('S/', '') || 0);
    const quantity = parseInt(input.value) || 0;
    const subtotalElement = row.querySelector('.form-control-plaintext, .subtotal');

    if (subtotalElement) {
        const subtotal = price * quantity;
        subtotalElement.textContent = `S/ ${subtotal.toFixed(2)}`;
    }
}

// Función para actualizar total general
function updateGrandTotal() {
    const subtotals = document.querySelectorAll('.form-control-plaintext, .subtotal');
    let grandTotal = 0;

    subtotals.forEach(element => {
        const value = parseFloat(element.textContent.replace('S/', '')) || 0;
        grandTotal += value;
    });

    const grandTotalElement = document.querySelector('.grand-total');
    if (grandTotalElement) {
        grandTotalElement.textContent = `S/ ${grandTotal.toFixed(2)}`;
    }
}

// Utilidades globales
const AppUtils = {
    // Formatear moneda
    formatCurrency: (amount) => {
        return new Intl.NumberFormat('es-PE', {
            style: 'currency',
            currency: 'PEN'
        }).format(amount);
    },

    // Formatear fecha
    formatDate: (dateString) => {
        return new Date(dateString).toLocaleDateString('es-PE', {
            year: 'numeric',
            month: 'long',
            day: 'numeric',
            hour: '2-digit',
            minute: '2-digit'
        });
    },

    // Mostrar loading
    showLoading: (element) => {
        element.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Cargando...';
        element.disabled = true;
    },

    // Ocultar loading
    hideLoading: (element, originalText) => {
        element.innerHTML = originalText;
        element.disabled = false;
    },

    // Mostrar notificación toast
    showToast: (message, type = 'info') => {
        // Implementación básica de toast
        const toast = document.createElement('div');
        toast.className = `alert alert-${type} alert-dismissible fade show`;
        toast.innerHTML = `
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        `;
        document.body.appendChild(toast);

        setTimeout(() => {
            toast.remove();
        }, 5000);
    }
};

// Inicializar cuando la página esté completamente cargada
window.addEventListener('load', function() {
    console.log('🍽️ Sabor Gourmet - Sistema cargado correctamente');
});