package adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

import com.example.pinmate.databinding.ItemRegionBinding; // класс, который студия сама собрала из item_region.xml
import models.RegionItem;
import models.VibeStyle; // лежит в models вместе с остальными классами

public class RegionAdapter extends ArrayAdapter<RegionItem> {

    // Конструктор: передаём контекст и список регионов
    public RegionAdapter(Context context, ArrayList<RegionItem> regions) {
        super(context, 0, regions); // 0 значит, что стандартный макет не берём, будем рисовать свой
    }

    // Вызывается для каждой карточки в ListView
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Заново надуваем XML и сразу получаем доступ ко всем полям карточки
        ItemRegionBinding binding = ItemRegionBinding.inflate(
                LayoutInflater.from(getContext()), parent, false);

        // Берём нужный регион по номеру строки
        RegionItem region = getItem(position);

        // Красим карточку в цвет вайба, подставляем название и описание
        binding.cardRegion.setCardBackgroundColor(VibeStyle.getColor(region.getVibe()));
        binding.tvRegionName.setText(region.getName());
        binding.tvSubtitle.setText(VibeStyle.getLabel(region.getVibe()));

        // Отдаём готовую карточку в ListView
        return binding.getRoot();
    }
}