<?php
class AutoXpert_Service_Search extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_service_search';
    }

    public function get_title() {
        return __('Service Search', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-search';
    }

    public function get_categories() {
        return ['autoxpert'];
    }

    public function get_script_depends() {
        return ['autoxpert-widgets'];
    }

    protected function register_controls() {
        $this->start_controls_section('content_section', [
            'label' => __('Content', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $this->add_control('placeholder', [
            'label'   => __('Search Placeholder', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Search services...', 'autoxpert-core'),
        ]);

        $this->add_control('button_text', [
            'label'   => __('Button Text', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('Search', 'autoxpert-core'),
        ]);

        $this->add_control('show_category_filter', [
            'label'   => __('Show Category Filter', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::SWITCHER,
            'default' => 'yes',
        ]);

        $this->add_control('no_results_text', [
            'label'   => __('No Results Text', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::TEXT,
            'default' => __('No services found matching your criteria.', 'autoxpert-core'),
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();
        wp_enqueue_script('autoxpert-widgets');

        $categories = $this->get_service_categories();
        $unique_id = 'ax-search-' . $this->get_id();
?>
        <div class="ax-service-search" id="<?php echo $unique_id; ?>">
            <div class="ax-search-form">
                <div class="ax-search-fields">
                    <div class="ax-search-input-wrap">
                        <input type="text" class="ax-search-input" placeholder="<?php echo esc_attr($settings['placeholder']); ?>" data-keyword="">
                        <span class="ax-search-icon"><i class="fas fa-search"></i></span>
                    </div>
                    <?php if ($settings['show_category_filter'] === 'yes' && !empty($categories)): ?>
                        <div class="ax-search-category-wrap">
                            <select class="ax-search-category">
                                <option value=""><?php _e('All Categories', 'autoxpert-core'); ?></option>
                                <?php foreach ($categories as $slug => $name): ?>
                                    <option value="<?php echo esc_attr($slug); ?>"><?php echo esc_html($name); ?></option>
                                <?php endforeach; ?>
                            </select>
                        </div>
                    <?php endif; ?>
                    <button class="ax-search-btn ax-btn ax-btn-primary"><?php echo esc_html($settings['button_text']); ?></button>
                </div>
            </div>
            <div class="ax-search-results"></div>
        </div>
<?php
    }

    private function get_service_categories() {
        $terms = get_terms(['taxonomy' => 'service_category', 'hide_empty' => false]);
        $options = [];
        foreach ($terms as $term) {
            $options[$term->slug] = $term->name;
        }
        return $options;
    }
}

