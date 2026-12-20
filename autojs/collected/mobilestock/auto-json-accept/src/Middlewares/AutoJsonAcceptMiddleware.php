<?php

namespace MobileStock\AutoJsonAccept\Middlewares;

use Closure;
use Illuminate\Http\Request as HttpRequest;
use Illuminate\Support\Facades\Request;
use Symfony\Component\HttpFoundation\Response;

class AutoJsonAcceptMiddleware
{
    public function handle(HttpRequest $request, Closure $next): Response
    {
        $originalRequest = clone $request;
        if (
            array_intersect(['', '*/*', null, '*'], Request::getAcceptableContentTypes()) ||
            empty(Request::getAcceptableContentTypes())
        ) {
            $originalRequest->headers->set('Accept', 'application/json');
            Request::swap($originalRequest);
        }

        return $next(Request::instance());
    }
}
