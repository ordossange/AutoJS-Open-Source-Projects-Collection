<?php
class AutoXpert_Hero_Section extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_hero_section';
    }

    public function get_title() {
        return __('Hero Section', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-site-title';
    }

    public function get_categories() {
        return ['autoxpert'];
    }

    protected function register_controls() {
        $this->start_controls_section('content_section', [
            'label' => __('Content', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $this->add_control('badge', [
            'label'   => __('Badge Text', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Trusted Car Service Since 2010', 'autoxpert-core'),
        ]);

        $this->add_control('title', [
            'label'   => __('Title', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Expert Car Servicing & Repair', 'autoxpert-core'),
        ]);

        $this->add_control('subtitle', [
            'label'   => __('Subtitle', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXTAREA,
            'default' => __('Professional automotive care with certified technicians. We keep your vehicle running at its best.', 'autoxpert-core'),
        ]);

        $this->add_control('btn_text', [
            'label'   => __('Button Text', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Book Appointment', 'autoxpert-core'),
        ]);

        $this->add_control('btn_url', [
            'label'   => __('Button URL', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::URL,
            'placeholder' => '#',
        ]);

        $this->add_control('background_image', [
            'label'   => __('Background Image', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::MEDIA,
        ]);

        $this->end_controls_section();

        $this->start_controls_section('stats_section', [
            'label' => __('Statistics', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $repeater = new \Elementor\Repeater();
        $repeater->add_control('number', [
            'label'   => __('Number', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => '15+',
        ]);
        $repeater->add_control('label', [
            'label'   => __('Label', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Years Experience', 'autoxpert-core'),
        ]);

        $this->add_control('stats', [
            'label'   => __('Statistics Items', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::REPEATER,
            'fields'  => $repeater->get_controls(),
            'default' => [
                ['number' => '15+', 'label' => 'Years Experience'],
                ['number' => '5000+', 'label' => 'Cars Serviced'],
                ['number' => '98%', 'label' => 'Happy Customers'],
                ['number' => '24/7', 'label' => 'Support Available'],
            ],
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();
?>
        <div class="ax-hero" style="background-image: url('<?php echo esc_url($settings['background_image']['url']); ?>');">
            <div class="ax-hero-overlay">
                <div class="ax-container">
                    <span class="ax-hero-badge"><?php echo esc_html($settings['badge']); ?></span>
                    <h1 class="ax-hero-title"><?php echo esc_html($settings['title']); ?></h1>
                    <p class="ax-hero-subtitle"><?php echo esc_html($settings['subtitle']); ?></p>
                    <?php if (!empty($settings['btn_text'])): ?>
                        <a href="<?php echo esc_url($settings['btn_url']['url']); ?>" class="ax-btn ax-btn-primary">
                            <?php echo esc_html($settings['btn_text']); ?>
                        </a>
                    <?php endif; ?>
                </div>
            </div>
            <?php if (!empty($settings['stats'])): ?>
                <div class="ax-stats-bar">
                    <?php foreach ($settings['stats'] as $stat): ?>
                        <div class="ax-stat-item">
                            <span class="ax-stat-number"><?php echo esc_html($stat['number']); ?></span>
                            <span class="ax-stat-label"><?php echo esc_html($stat['label']); ?></span>
                        </div>
                    <?php endforeach; ?>
                </div>
            <?php endif; ?>
        </div>
<?php
    }
}
