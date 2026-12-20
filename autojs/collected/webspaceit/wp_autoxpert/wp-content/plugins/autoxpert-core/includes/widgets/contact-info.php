<?php
class AutoXpert_Contact_Info extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_contact_info';
    }

    public function get_title() {
        return __('Contact Info', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-email-field';
    }

    public function get_categories() {
        return ['autoxpert'];
    }

    protected function register_controls() {
        $this->start_controls_section('content_section', [
            'label' => __('Contact Details', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $this->add_control('phone', [
            'label'   => __('Phone', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => '+1 (555) 123-4567',
        ]);

        $this->add_control('email', [
            'label'   => __('Email', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => 'info@autoxpert.com',
        ]);

        $this->add_control('address', [
            'label'   => __('Address', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXTAREA,
            'default' => '123 Auto Lane, Car City, CA 90210',
        ]);

        $this->add_control('hours', [
            'label'   => __('Business Hours', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXTAREA,
            'default' => 'Mon-Fri: 8:00 AM - 6:00 PM' . "\n" . 'Sat: 9:00 AM - 4:00 PM' . "\n" . 'Sun: Closed',
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();
?>
        <div class="ax-contact-info">
            <div class="ax-contact-item">
                <span class="ax-contact-icon"><i class="fas fa-phone-alt"></i></span>
                <div>
                    <strong><?php _e('Phone', 'autoxpert-core'); ?></strong>
                    <a href="tel:<?php echo esc_attr(preg_replace('/[^0-9+]/', '', $settings['phone'])); ?>">
                        <?php echo esc_html($settings['phone']); ?>
                    </a>
                </div>
            </div>
            <div class="ax-contact-item">
                <span class="ax-contact-icon"><i class="fas fa-envelope"></i></span>
                <div>
                    <strong><?php _e('Email', 'autoxpert-core'); ?></strong>
                    <a href="mailto:<?php echo esc_attr($settings['email']); ?>">
                        <?php echo esc_html($settings['email']); ?>
                    </a>
                </div>
            </div>
            <div class="ax-contact-item">
                <span class="ax-contact-icon"><i class="fas fa-map-marker-alt"></i></span>
                <div>
                    <strong><?php _e('Address', 'autoxpert-core'); ?></strong>
                    <span><?php echo nl2br(esc_html($settings['address'])); ?></span>
                </div>
            </div>
            <div class="ax-contact-item">
                <span class="ax-contact-icon"><i class="fas fa-clock"></i></span>
                <div>
                    <strong><?php _e('Hours', 'autoxpert-core'); ?></strong>
                    <span><?php echo nl2br(esc_html($settings['hours'])); ?></span>
                </div>
            </div>
        </div>
<?php
    }
}
