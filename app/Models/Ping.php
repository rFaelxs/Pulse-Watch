<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\BelongsTo;

class Ping extends Model
{
    protected $primaryKey = 'cd_ping';

    protected $fillable = [
        'cd_service',
        'nr_status_code',
        'nr_tempo_resposta_ms',
        'st_sucesso',
        'ds_erro',
        'dt_verificacao',
    ];

    protected $casts = [
        'st_sucesso' => 'boolean',
        'nr_status_code' => 'integer',
        'nr_tempo_resposta_ms' => 'integer',
        'dt_verificacao' => 'datetime',
    ];

    public function service(): BelongsTo
    {
        return $this->belongsTo(Service::class, 'cd_service', 'cd_service');
    }
}
