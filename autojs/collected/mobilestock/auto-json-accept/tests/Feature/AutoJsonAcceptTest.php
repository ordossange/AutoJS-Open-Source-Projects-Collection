<?php

namespace Tests\Feature;

use Illuminate\Support\Facades\Route;
use Symfony\Component\HttpKernel\Exception\NotFoundHttpException;

it('should return response with application/json accept header', function ($headerAccepts) {
    Route::get('/test', function () {
        throw new NotFoundHttpException('Rota não encontrada');
    });
    $response = $this->get('/test', ['Accept' => $headerAccepts]);
    $response->assertStatus(404)->assertHeader('Content-Type', 'application/json');
})->with([
    "''" => [''],
    '*/*' => ['*/*'],
    'null' => [null],
    '*' => ['*'],
    '*/*, *' => ['*/*, *'],
    'text/html,*/*' => ['text/html, */*'],
    'aplication/json' => ['application/json'],
    '*/*, application/json' => ['*/*', 'application/json'],
]);

it('should return response with accept header provided', function ($headerAccepts) {
    Route::get('/test', function () {
        throw new NotFoundHttpException('Rota não encontrada');
    });
    $response = $this->get('/test', ['Accept' => $headerAccepts]);
    $response->assertStatus(404)->assertHeader('Content-Type', 'text/html; charset=UTF-8');
})->with([
    'text/html' => ['text/html'],
    'random/text' => ['random/text'],
]);

it(
    'should return response with application/json accept header in a request without a header accept present',
    function () {
        Route::get('/test', function () {
            throw new NotFoundHttpException('Rota não encontrada');
        });

        $response = $this->get('/test');
        $response->assertStatus(404)->assertHeader('Content-Type', 'application/json');
    }
)->with([
    'text/html' => ['text/html'],
    'random/text' => ['random/text'],
]);
