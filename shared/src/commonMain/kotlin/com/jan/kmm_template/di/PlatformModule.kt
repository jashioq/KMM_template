package com.jan.kmm_template.di

import org.koin.core.module.Module

/** Platform bindings: the single DataStore instance, whose file path differs per platform. */
expect val platformModule: Module
