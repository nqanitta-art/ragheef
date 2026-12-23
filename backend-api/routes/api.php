<?php Route::get("/health", fn() => response()->json(["status" => "ok"]));
