<?php
class AutoXpert_Service_Card extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_service_card';
    }

    public function get_title() {
        return __('Service Card', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-icon-box';
    }

    public function get_categories() {
        return ['autoxpert'];
    }

    protected function register_controls() {
        $this->start_controls_section('content_section', [
            'label' => __('Content', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $this->add_control('icon', [
            'label'   => __('Icon', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::ICONS,
            'default' => ['value' => 'fas fa-car', 'library' => 'fa-solid'],
        ]);

        $this->add_control('title', [
            'label'   => __('Title', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Oil Change', 'autoxpert-core'),
        ]);

        $this->add_control('description', [
            'label'   => __('Description', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXTAREA,
            'default' => __('Full synthetic oil change with filter replacement and fluid top-off.', 'autoxpert-core'),
        ]);

        $this->add_control('price', [
            'label'   => __('Price', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => 'BDT 4,999',
        ]);

        $this->add_control('btn_text', [
            'label'   => __('Button Text', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Learn More', 'autoxpert-core'),
        ]);

        $this->add_control('btn_url', [
            'label'   => __('Button URL', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::URL,
            'placeholder' => '#',
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();
?>
        <div class="ax-service-card">
            <div class="ax-service-icon">
                <?php \Elementor\Icons_Manager::render_icon($settings['icon'], ['aria-hidden' => 'true']); ?>
            </div>
            <h3 class="ax-service-title"><?php echo esc_html($settings['title']); ?></h3>
            <p class="ax-service-desc"><?php echo esc_html($settings['description']); ?></p>
            <span class="ax-service-price"><?php echo esc_html($settings['price']); ?></span>
            <?php if (!empty($settings['btn_text'])): ?>
                <a href="<?php echo esc_url($settings['btn_url']['url']); ?>" class="ax-btn ax-btn-outline">
                    <?php echo esc_html($settings['btn_text']); ?>
                </a>
            <?php endif; ?>
        </div>
<?php
    }
}
