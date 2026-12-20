<?php
class AutoXpert_Team_Grid extends \Elementor\Widget_Base {

    public function get_name() {
        return 'autoxpert_team_grid';
    }

    public function get_title() {
        return __('Team Grid', 'autoxpert-core');
    }

    public function get_icon() {
        return 'eicon-person';
    }

    public function get_categories() {
        return ['autoxpert'];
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
                'all'     => __('All Team Members', 'autoxpert-core'),
                'manual'  => __('Manual Selection', 'autoxpert-core'),
            ],
            'default' => 'all',
        ]);

        $this->add_control('member_ids', [
            'label'       => __('Select Members', 'autoxpert-core'),
            'type'        => \Elementor\Controls_Manager::SELECT2,
            'options'     => $this->get_team_members(),
            'multiple'    => true,
            'condition'   => ['query_type' => 'manual'],
        ]);

        $this->add_control('columns', [
            'label'   => __('Columns', 'autoxpert-core'),
            'type'    => \Elementor\Controls_Manager::SELECT,
            'options' => ['2' => '2', '3' => '3', '4' => '4'],
            'default' => '3',
        ]);

        $this->end_controls_section();
    }

    protected function render() {
        $settings = $this->get_settings_for_display();

        $args = [
            'post_type'      => 'team_member',
            'posts_per_page' => -1,
            'post_status'    => 'publish',
        ];

        if ($settings['query_type'] === 'manual' && !empty($settings['member_ids'])) {
            $args['post__in'] = $settings['member_ids'];
        }

        $query = new \WP_Query($args);
        $cols = $settings['columns'];
?>
        <div class="ax-team-grid" style="--ax-cols: <?php echo $cols; ?>">
            <?php if ($query->have_posts()): ?>
                <?php while ($query->have_posts()): $query->the_post();
                    $position = get_post_meta(get_the_ID(), '_team_position', true);
                    $fb = get_post_meta(get_the_ID(), '_team_social_fb', true);
                    $tw = get_post_meta(get_the_ID(), '_team_social_tw', true);
                    $li = get_post_meta(get_the_ID(), '_team_social_li', true);
                    $ig = get_post_meta(get_the_ID(), '_team_social_ig', true);
                ?>
                    <div class="ax-team-card">
                        <?php if (has_post_thumbnail()): ?>
                            <div class="ax-team-photo">
                                <?php the_post_thumbnail('medium'); ?>
                            </div>
                        <?php endif; ?>
                        <h3 class="ax-team-name"><?php the_title(); ?></h3>
                        <?php if ($position): ?>
                            <span class="ax-team-position"><?php echo esc_html($position); ?></span>
                        <?php endif; ?>
                        <div class="ax-team-social">
                            <?php if ($fb): ?><a href="<?php echo esc_url($fb); ?>" class="ax-social-link"><i class="fab fa-facebook-f"></i></a><?php endif; ?>
                            <?php if ($tw): ?><a href="<?php echo esc_url($tw); ?>" class="ax-social-link"><i class="fab fa-twitter"></i></a><?php endif; ?>
                            <?php if ($li): ?><a href="<?php echo esc_url($li); ?>" class="ax-social-link"><i class="fab fa-linkedin-in"></i></a><?php endif; ?>
                            <?php if ($ig): ?><a href="<?php echo esc_url($ig); ?>" class="ax-social-link"><i class="fab fa-instagram"></i></a><?php endif; ?>
                        </div>
                    </div>
                <?php endwhile; ?>
            <?php endif; ?>
        </div>
<?php
        wp_reset_postdata();
    }

    private function get_team_members() {
        $members = get_posts(['post_type' => 'team_member', 'posts_per_page' => -1, 'post_status' => 'publish']);
        $options = [];
        foreach ($members as $m) {
            $options[$m->ID] = $m->post_title;
        }
        return $options;
    }
}
