<?php
class AutoXpert_Testimonials_Slider extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_testimonials_slider';
    }

    public function get_title() {
        return __('Testimonials Slider', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-testimonial-carousel';
    }

    public function get_categories() {
        return ['autoxpert'];
    }

    public function get_script_depends() {
        return ['imagesloaded', 'jquery-slick'];
    }

    public function get_style_depends() {
        return ['font-awesome'];
    }

    protected function register_controls() {
        $this->start_controls_section('content_section', [
            'label' => __('Content', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $this->add_control('query_type', [
            'label'   => __('Source', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::SELECT,
            'options' => [
                'all'     => __('All Testimonials', 'autoxpert-core'),
                'manual'  => __('Manual Selection', 'autoxpert-core'),
            ],
            'default' => 'all',
        ]);

        $this->add_control('testimonial_ids', [
            'label'       => __('Select Testimonials', 'autoxpert-core'),
            'type'        => \Elementor\Controls_Manager::SELECT2,
            'options'     => $this->get_testimonials(),
            'multiple'    => true,
            'condition'   => ['query_type' => 'manual'],
        ]);

        $this->add_control('autoplay', [
            'label'   => __('Autoplay', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::SWITCHER,
            'default' => 'yes',
        ]);

        $this->add_control('autoplay_speed', [
            'label'   => __('Autoplay Speed (ms)', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::NUMBER,
            'default' => 5000,
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();

        $args = [
            'post_type'      => 'testimonial',
            'posts_per_page' => -1,
            'post_status'    => 'publish',
        ];

        if ($settings['query_type'] === 'manual' && !empty($settings['testimonial_ids'])) {
            $args['post__in'] = $settings['testimonial_ids'];
        }

        $query = new \WP_Query($args);
        wp_enqueue_script('autoxpert-widgets');

        $autoplay = $settings['autoplay'] === 'yes' ? 'true' : 'false';
        $speed = $settings['autoplay_speed'];
?>
        <div class="ax-testimonials-slider" data-autoplay="<?php echo $autoplay; ?>" data-speed="<?php echo $speed; ?>">
            <?php if ($query->have_posts()): ?>
                <?php while ($query->have_posts()): $query->the_post();
                    $rating = (int) get_post_meta(get_the_ID(), '_testimonial_rating', true);
                    $customer_info = get_post_meta(get_the_ID(), '_testimonial_customer_info', true);
                ?>
                    <div class="ax-testimonial-card">
                        <div class="ax-testimonial-stars">
                            <?php for ($i = 1; $i <= 5; $i++): ?>
                                <span class="ax-star <?php echo $i <= $rating ? 'ax-star-filled' : ''; ?>">&#9733;</span>
                            <?php endfor; ?>
                        </div>
                        <div class="ax-testimonial-text">
                            <?php the_content(); ?>
                        </div>
                        <div class="ax-testimonial-author">
                            <?php if (has_post_thumbnail()): ?>
                                <?php the_post_thumbnail('thumbnail', ['class' => 'ax-testimonial-avatar']); ?>
                            <?php endif; ?>
                            <div class="ax-testimonial-meta">
                                <strong class="ax-testimonial-name"><?php the_title(); ?></strong>
                                <?php if ($customer_info): ?>
                                    <span class="ax-testimonial-info"><?php echo esc_html($customer_info); ?></span>
                                <?php endif; ?>
                            </div>
                        </div>
                    </div>
                <?php endwhile; ?>
            <?php endif; ?>
        </div>
<?php
        wp_reset_postdata();
    }

    private function get_testimonials() {
        $items = get_posts(['post_type' => 'testimonial', 'posts_per_page' => -1, 'post_status' => 'publish']);
        $options = [];
        foreach ($items as $item) {
            $options[$item->ID] = $item->post_title;
        }
        return $options;
    }
}
