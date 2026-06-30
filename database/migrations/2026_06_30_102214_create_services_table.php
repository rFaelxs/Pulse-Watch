<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    public function up(): void
    {
        Schema::create('services', function (Blueprint $table) {
            $table->id('cd_service');
            $table->string('nm_nome');
            $table->string('ds_url');
            $table->string('nm_metodo')->default('GET');
            $table->unsignedInteger('nr_intervalo')->default(60);
            $table->unsignedSmallInteger('nr_status_esperado')->default(200);
            $table->boolean('st_ativo')->default(true);
            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('services');
    }
};
