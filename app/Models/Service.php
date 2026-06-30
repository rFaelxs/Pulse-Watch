<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\HasMany;

class Service extends Model
{
    protected $primaryKey = 'cd_service';

    protected $fillable = [
        'nm_nome',
        'ds_url',
        'nm_metodo',
        'nr_intervalo',
        'nr_status_esperado',
        'st_ativo',
    ];

    protected $casts = [
        'st_ativo' => 'boolean',
        'nr_intervalo' => 'integer',
        'nr_status_esperado' => 'integer',
    ];

    public function pings(): HasMany
    {
        return $this->hasMany(Ping::class, 'cd_service', 'cd_service');
    }
}
