<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    public function up(): void
    {
        Schema::create('pings', function (Blueprint $table) {
            $table->id('cd_ping');
            $table->foreignId('cd_service')->constrained('services', 'cd_service')->cascadeOnDelete();
            $table->unsignedSmallInteger('nr_status_code')->nullable();
            $table->unsignedInteger('nr_tempo_resposta_ms')->nullable();
            $table->boolean('st_sucesso');
            $table->text('ds_erro')->nullable();
            $table->timestamp('dt_verificacao');
            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('pings');
    }
};
