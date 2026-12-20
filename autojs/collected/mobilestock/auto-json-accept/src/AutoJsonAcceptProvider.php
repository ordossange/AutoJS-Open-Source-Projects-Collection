<?php

namespace MobileStock\AutoJsonAccept;

use Illuminate\Foundation\Http\Kernel;
use Illuminate\Support\Facades\App;
use Illuminate\Support\ServiceProvider;
use MobileStock\AutoJsonAccept\Middlewares\AutoJsonAcceptMiddleware;

class AutoJsonAcceptProvider extends ServiceProvider
{
    public function boot()
    {
        $httpKernel = App::make(\Illuminate\Contracts\Http\Kernel::class);

        if ($httpKernel instanceof Kernel) {
            $httpKernel->pushMiddleware(AutoJsonAcceptMiddleware::class);
        }
    }
}
