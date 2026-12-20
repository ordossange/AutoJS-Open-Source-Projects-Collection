import pygame
import sys
import random

pygame.init()

width = 800
height = 600

screen = pygame.display.set_mode((width, height))
pygame.display.set_caption('Snake Game')

snake_pos = [100, 50]
snake_body = [[100, 50], [90, 50], [80, 50]]

fruit_pos = [random.randint(0, width - 10), random.randint(0, height - 10)]

speed = 10

direction = 'RIGHT'

while True:
    for event in pygame.event.get():
        if event.type == pygame.QUIT:
            pygame.quit()
            sys.exit()
        elif event.type == pygame.KEYDOWN:
            if event.key == pygame.K_UP:
                direction = 'UP'
            elif event.key == pygame.K_DOWN:
                direction = 'DOWN'
            elif event.key == pygame.K_LEFT:
                direction = 'LEFT'
            elif event.key == pygame.K_RIGHT:
                direction = 'RIGHT'

    if direction == 'UP':
        snake_pos[1] -= speed
    elif direction == 'DOWN':
        snake_pos[1] += speed
    elif direction == 'LEFT':
        snake_pos[0] -= speed
    elif direction == 'RIGHT':
        snake_pos[0] += speed

    snake_body.insert(0, list(snake_pos))

    if snake_pos[0] >= width or snake_pos[0] < 0:
        pygame.quit()
        sys.exit()
    elif snake_pos[1] >= height or snake_pos[1] < 0:
        pygame.quit()
        sys.exit()

    if snake_pos in snake_body[:-1]:
        pygame.quit()
        sys.exit()

    if snake_pos == list(fruit_pos):
        fruit_pos = [random.randint(0, width - 10), random.randint(0, height - 10)]
    else:
        snake_body.pop()

    screen.fill((0, 0, 0))

    for pos in snake_body:
        pygame.draw.rect(screen, (17, 241, 255), pygame.Rect(pos[0], pos[1], 10, 10))
    pygame.draw.rect(screen, (255, 0, 0), pygame.Rect(fruit_pos[0], fruit_pos[1], 10, 10))

    pygame.display.update()

    pygame.time.Clock().tick(60)