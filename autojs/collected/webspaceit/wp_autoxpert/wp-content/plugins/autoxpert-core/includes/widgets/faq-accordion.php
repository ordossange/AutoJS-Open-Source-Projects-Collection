<?php
class AutoXpert_FAQ_Accordion extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_faq_accordion';
    }

    public function get_title() {
        return __('FAQ Accordion', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-accordion';
    }

    public function get_categories() {
        return ['autoxpert'];
    }

    protected function register_controls() {
        $this->start_controls_section('content_section', [
            'label' => __('Content', 'autoxpert-core'),
            'tab'   => \Elementor\Controls_Manager::TAB_CONTENT,
        ]);

        $this->add_control('source', [
            'label'   => __('Source', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::SELECT,
            'options' => [
                'cpt'    => __('From FAQs', 'autoxpert-core'),
                'manual' => __('Manual Items', 'autoxpert-core'),
            ],
            'default' => 'cpt',
        ]);

        $repeater = new \Elementor\Repeater();
        $repeater->add_control('question', [
            'label' => __('Question', 'autoxpert-core'),
            'type'  => \Elementor\Controls_Manager::TEXT,
        ]);
        $repeater->add_control('answer', [
            'label' => __('Answer', 'autoxpert-core'),
            'type'  => \Elementor\Controls_Manager::WYSIWYG,
        ]);

        $this->add_control('manual_items', [
            'label'     => __('FAQ Items', 'autoxpert-core'),
            'type'      => \Elementor\Controls_Manager::REPEATER,
            'fields'    => $repeater->get_controls(),
            'condition' => ['source' => 'manual'],
            'default'   => [
                ['question' => 'How often should I service my car?', 'answer' => 'Most manufacturers recommend servicing every 12 months or 12,000 miles, whichever comes first.'],
                ['question' => 'Do you offer warranty on repairs?', 'answer' => 'Yes, all our repairs come with a 12-month or 12,000-mile warranty.'],
            ],
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();

        if ($settings['source'] === 'cpt') {
            $query = new \WP_Query([
                'post_type'      => 'faq',
                'posts_per_page' => -1,
                'post_status'    => 'publish',
            ]);
            $items = [];
            while ($query->have_posts()) {
                $query->the_post();
                $items[] = ['question' => get_the_title(), 'answer' => get_the_content()];
            }
            wp_reset_postdata();
        } else {
            $items = $settings['manual_items'];
        }
?>
        <div class="ax-faq-accordion">
            <?php foreach ($items as $index => $item): ?>
                <div class="ax-faq-item">
                    <button class="ax-faq-question" aria-expanded="false">
                        <span><?php echo esc_html($item['question']); ?></span>
                        <span class="ax-faq-icon">+</span>
                    </button>
                    <div class="ax-faq-answer" style="display: none;">
                        <?php echo wp_kses_post($item['answer']); ?>
                    </div>
                </div>
            <?php endforeach; ?>
        </div>
<?php
    }
}
