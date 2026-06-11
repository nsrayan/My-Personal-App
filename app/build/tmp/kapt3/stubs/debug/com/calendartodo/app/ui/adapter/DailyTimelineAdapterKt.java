package com.calendartodo.app.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.calendartodo.app.R;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import com.calendartodo.app.data.model.TimeSlot;
import com.calendartodo.app.databinding.ItemSlotHeaderBinding;
import com.calendartodo.app.databinding.ItemTaskCardBinding;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0004"}, d2 = {"VIEW_TYPE_EMPTY", "", "VIEW_TYPE_SLOT", "VIEW_TYPE_TASK", "app_debug"})
public final class DailyTimelineAdapterKt {
    private static final int VIEW_TYPE_SLOT = 0;
    private static final int VIEW_TYPE_TASK = 1;
    private static final int VIEW_TYPE_EMPTY = 2;
}